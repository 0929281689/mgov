package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.Department;
import com.tist.domain.DepartmentType;
import com.tist.security.SecurityContext;
import com.tist.service.DepartmentService;
import com.tist.service.FileAttachService;
import com.tist.service.LocaleMessageService;
import com.tist.util.AuthorityHelper;
import com.tist.util.EnumUtils;

/**
 * 單位管理
 * 
 * @author Franky
 */
@Controller("adminDepartmentController")
@RequestMapping("/admin/department")
public class DepartmentController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DepartmentController.class);

    private static final String VIEW_INDEX = "/admin/department/department-index";
    private static final String VIEW_INPUT = "/admin/department/department-input";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource(name = "departmentService")
    private DepartmentService departmentService;

    @Resource(name = "fileAttachService")
    private FileAttachService fileAttachService;

    @Resource
    private LocaleMessageService localeMessageService;

    /** 單位類型 */
    private Map<String, DepartmentType> types = null;

    /** 開通虛擬化選項 */
    private Map<String, String> cloudOpens = null;

    /** 停用選項 */
    private Map<String, String> disables = null;

    @ModelAttribute("types")
    public Map<String, DepartmentType> getTypes() {
        if (null == types) {
            types = EnumUtils.getMap(DepartmentType.class);
        }
        return types;
    }

    @ModelAttribute("cloudOpens")
    public Map<String, String> getCloudOpens() {
        if (null == cloudOpens) {
            cloudOpens = new LinkedHashMap<>();
            cloudOpens.put("true", localeMessageService.getMessage("department.cloud.enable"));
        }
        return cloudOpens;
    }

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == disables) {
            disables = new LinkedHashMap<>();
            disables.put("true", localeMessageService.getMessage("department.disable.yes"));
        }
        return disables;
    }

    /**
     * 預設畫面
     * 
     * @param queryContext
     *            查詢相關設定
     * @param model
     * @return
     */
    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        QueryContext context = (null != queryContext) ? queryContext : new QueryContext();
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        context.getConditions().put("ge-left", helper.getDepartmentLeft().toString());
        context.getConditions().put("le-left", helper.getDepartmentRight().toString());

        Page<Department> page = departmentService.queryAll(context);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /**
     * 匯出
     * 
     * @param queryContext
     *            查詢相關設定
     * @param response
     */
    @RequestMapping(UrlPattern.EXPORT)
    public void export(
        @ModelAttribute("queryContext") QueryContext queryContext,
        HttpServletResponse response) {

        QueryContext context = (null != queryContext) ? queryContext : new QueryContext();
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        context.getConditions().put("ge-left", helper.getDepartmentLeft().toString());
        context.getConditions().put("le-left", helper.getDepartmentRight().toString());

        try (InputStream excelTemplate = DepartmentController.class
            .getResourceAsStream("/jxls/department.xlsx")) {
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader("Content-Disposition", "attachment;filename=department.xlsx");
            try (OutputStream output = response.getOutputStream();
                InputStream input = departmentService
                    .createListReport(context.getConditions(), excelTemplate)) {
                IOUtils.copy(input, output);
                response.flushBuffer();
            }

        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }

    /**
     * 新增畫面
     * 
     * @param model
     * @return
     */
    @RequestMapping(value = UrlPattern.ADD, method = RequestMethod.GET)
    public String add(Model model) {
        Department department = new Department();
        model.addAttribute("department", department);
        model.addAttribute("parentIds", new ArrayList<String>());
        return VIEW_INPUT;
    }

    /**
     * 儲存
     * 
     * @param department
     *            單位資料
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    public String save(
        @Valid @ModelAttribute("department") Department department,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            departmentService.save(department);
        }
        return viewName;
    }

    /**
     * 編輯畫面
     * 
     * @param id
     *            主檔識別碼
     * @param model
     * @return
     */
    @RequestMapping(value = UrlPattern.EDIT, method = RequestMethod.GET)
    public String edit(@PathVariable("id") String id, Model model) {
        Department department = departmentService.findOne(id);
        model.addAttribute("department", department);
        List<String> parentIds = getParentIds(department);
        Collections.reverse(parentIds);
        model.addAttribute("parentIds", parentIds);
        return VIEW_INPUT;
    }

    private List<String> getParentIds(Department depart) {
        List<String> ids = new ArrayList<>();
        Department parent = depart.getParent();
        if (parent != null) {
            ids.add(parent.getId());
            ids.addAll(getParentIds(parent));
        }
        return ids;
    }

    /**
     * 更新資料
     * 
     * @param department
     *            單位資料
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    public String update(
        @Valid @ModelAttribute("department") Department department,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            departmentService.update(department);
        }
        return viewName;
    }

    /**
     * 刪除
     * 
     * @param id
     *            主檔識別碼
     * @return
     */
    @RequestMapping(value = UrlPattern.DELETE, method = RequestMethod.GET)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        Department target = departmentService.delete(id);
        return target != null;
    }

    /**
     * 查詢指定單位的下層單位資料
     * 
     * @param parentId
     *            單位識別碼
     * @return
     */
    @RequestMapping(UrlPattern.QUERY)
    @ResponseBody
    public List<Department> query(
        @RequestParam(value = "parentId", required = false) String parentId) {
        List<Department> result;
        if (StringUtils.isEmpty(parentId)) {
            result = departmentService.findByParentIsNullOrderBySortAsc();
        } else {
            result = departmentService.findByParentIdOrderBySortAsc(parentId);
        }
        return result;
    }

    /**
     * 相關連結查詢的名稱關鍵字
     * 
     * @param likeName
     * @return
     */
    @RequestMapping(value = "/findByNameLikeForHomeLink", method = RequestMethod.POST)
    @ResponseBody
    public List<Department> findByNameLikeForHomeLink(@RequestParam("like-name") String likeName) {
        List<Department> list = new ArrayList<>();
        if (!StringUtils.isEmpty(likeName)) {
            AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
            Collection<DepartmentType> departmentTypes = new HashSet<>();
            departmentTypes.add(DepartmentType.中央);
            departmentTypes.add(DepartmentType.縣市);
            departmentTypes.add(DepartmentType.社區據點);
            list = departmentService.findByLeftBetweenAndTypesInAndNameLike(
                helper.getDepartmentLeft(),
                helper.getDepartmentRight(),
                departmentTypes,
                "%" + likeName + "%");
        }
        return list;
    }

    /**
     * 以名稱當關鍵搜尋資料
     * 
     * @param likeName
     * @return
     */
    @RequestMapping(value = "query-like", method = RequestMethod.POST)
    @ResponseBody
    public List<Department> queryLike(@RequestParam("name") String name) {
        List<Department> list = new ArrayList<>();
        if (!StringUtils.isEmpty(name)) {
            AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
            Map<String, String> conditions = new HashMap<>();
            conditions.put("ge-left", helper.getDepartmentLeft().toString());
            conditions.put("le-left", helper.getDepartmentRight().toString());
            conditions.put("like-name", name);
            list = departmentService.queryAll(conditions);
        }
        return list;
    }
}
