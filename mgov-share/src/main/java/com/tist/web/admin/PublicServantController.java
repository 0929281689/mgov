package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tist.bean.QueryContext;
import com.tist.bean.tree.Node;
import com.tist.config.MgovConfig;
import com.tist.constant.UrlPattern;
import com.tist.domain.Department;
import com.tist.domain.DepartmentType;
import com.tist.domain.PublicServant;
import com.tist.service.CountryCodeService;
import com.tist.service.DepartmentService;
import com.tist.service.LocaleMessageService;
import com.tist.service.PublicServantService;
import com.tist.service.RoleService;
import com.tist.util.JsonUtils;

/**
 * 公務帳號管理
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.PublicServantController")
@RequestMapping("/admin/public-servant")
public class PublicServantController {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(PublicServantController.class);

    private static final String VIEW_INDEX = "/admin/public-servant/public-servant-index";
    private static final String VIEW_INPUT = "/admin/public-servant/public-servant-input";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource
    private PublicServantService publicServantService;

    @Resource
    private RoleService roleService;

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private LocaleMessageService localeMessageService;

    @Resource
    private MgovConfig mgovConfig;

    @Resource
    private DepartmentService departmentService;

    /** 停用選項 */
    private Map<String, String> disables = null;

    /** 鄉鎮 */
    private Map<String, String> towns;

    /** 村里 */
    private Map<String, Map<String, String>> villages;

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == disables) {
            disables = new LinkedHashMap<>();
            disables
                .put("true", localeMessageService.getMessage("department.disable.yes"));
        }
        return disables;
    }

    @ModelAttribute("towns")
    public Map<String, String> getTowns() {
        if (null == towns) {
            towns = countryCodeService.findMapByParentCode(mgovConfig.getCityCode());
        }
        return towns;
    }

    @ModelAttribute("villages")
    public Map<String, Map<String, String>> getVillages() {
        if (null == villages) {
            villages = countryCodeService
                .findNestedMapByParentCode(mgovConfig.getCityCode());
        }
        return villages;
    }

    /**
     * 預設畫面
     * 
     * @param queryContext
     *            查詢相關設定
     * @param model
     * @return
     */
    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(
        @ModelAttribute("queryContext") QueryContext queryContext,
        Model model) {
        QueryContext context = (null != queryContext) ? queryContext : new QueryContext();
        Page<PublicServant> page = publicServantService.queryAll(context);
        model.addAttribute("page", page);

        return VIEW_INDEX;
    }

    /**
     * 取得單位的代碼與上層的代碼
     * 
     * @param depart
     *            要查詢的單位
     * @return
     */
    private List<String> getDepartIds(Department depart) {
        List<String> ids = new ArrayList<>();
        if (depart != null) {
            ids.add(depart.getId());
            if (depart.getParent() != null) {
                ids.addAll(getDepartIds(depart.getParent()));
            }
        }
        return ids;
    }

    /**
     * 編輯畫面
     * 
     * @param id
     *            主檔的代碼
     * @param model
     * @return
     */
    @GetMapping(UrlPattern.EDIT)
    public String edit(@PathVariable("id") String id, Model model) {
        PublicServant publicServant = publicServantService.findOne(id);
        List<String> departIds = getDepartIds(publicServant.getDepartment());
        Collections.reverse(departIds);
        String rolesJson = "[]";
        List<Node> roles = roleService.findAllNodesByUser(publicServant);
        try {
            rolesJson = JsonUtils.stringify(roles);
        } catch (JsonProcessingException e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
        model.addAttribute("main", publicServant);
        model.addAttribute("departIds", departIds);
        model.addAttribute("rolesJson", rolesJson);
        return VIEW_INPUT;
    }

    /**
     * 更新資料
     * 
     * @param main
     *            使用者資料
     * @param result
     *            資料驗證結果
     * @return
     */
    @PostMapping(UrlPattern.UPDATE)
    public String update(
        @Valid @ModelAttribute("main") PublicServant main,
        BindingResult result) {
        List<String> roleIds = main
            .getRoles()
            .stream()
            .map(role -> role.getId())
            .collect(Collectors.toList());
        main.setRoles(roleService.findAll(roleIds).stream().collect(Collectors.toSet()));
        String viewName = REDIRECT_INDEX;
        if (result.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            publicServantService.update(main);
        }
        return viewName;
    }

    /**
     * 新增畫面
     * 
     * @param model
     * @return
     */
    @GetMapping(UrlPattern.ADD)
    public String add(Model model) {
        PublicServant main = new PublicServant();
        String rolesJson = "[]";
        List<Node> roles = roleService.findAllNodes();
        try {
            rolesJson = JsonUtils.stringify(roles);
        } catch (JsonProcessingException e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
        model.addAttribute("main", main);
        model.addAttribute("rolesJson", rolesJson);
        return VIEW_INPUT;
    }

    /**
     * 儲存
     * 
     * @param main
     *            使用者資料
     * @param result
     *            資料驗證結果
     * @return
     */
    @PostMapping(UrlPattern.SAVE)
    public String save(
        @Valid @ModelAttribute("main") PublicServant main,
        BindingResult result) {
        String viewName = REDIRECT_INDEX;
        List<String> roleIds = main
            .getRoles()
            .stream()
            .map(role -> role.getId())
            .collect(Collectors.toList());
        main.setRoles(roleService.findAll(roleIds).stream().collect(Collectors.toSet()));
        if (result.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            publicServantService.save(main);
        }
        return viewName;
    }

    /**
     * 刪除資料
     * 
     * @param id
     * @return
     */
    @GetMapping(UrlPattern.DELETE)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        PublicServant target = publicServantService.delete(id);
        return target != null;
    }

    /**
     * 匯出
     * 
     * @param queryContext
     *            查詢相關設定
     * @param response
     */
    @PostMapping(UrlPattern.EXPORT)
    public void export(
        @ModelAttribute("queryContext") QueryContext queryContext,
        HttpServletResponse response) {
        QueryContext context = (null != queryContext) ? queryContext : new QueryContext();
        context.getConditions().put("class", PublicServant.class.getName());

        try (InputStream excelTemplate = PublicServantController.class
            .getResourceAsStream("/jxls/public-servant.xlsx")) {
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader(
                "Content-Disposition",
                "attachment;filename=public-servant.xlsx");
            try (OutputStream output = response.getOutputStream();
                InputStream input = publicServantService
                    .createListReport(context.getConditions(), excelTemplate)) {
                IOUtils.copy(input, output);
                response.flushBuffer();
            }

        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }

    /**
     * 查詢鄉鎮等級的單位
     * 
     * @return
     */
    @GetMapping("departments")
    @ResponseBody
    public List<Department> departments() {
        return departmentService.findByTypesOrderBySortAsc(DepartmentType.鄉鎮區);
    }

    @PostMapping("employee")
    @ResponseBody
    public List<PublicServant> employee(
        @RequestParam("departmentId") String departmentId) {
        return publicServantService.findAll("department.id", departmentId);
    }
}
