package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.LinkedHashMap;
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
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.HomeLink;
import com.tist.domain.HomeLinkType;
import com.tist.security.SecurityContext;
import com.tist.service.DepartmentService;
import com.tist.service.HomeLinkService;
import com.tist.util.AuthorityHelper;

/**
 * 相關連結
 * 
 * @author Andy
 *
 */
@Controller("adminHomeLinkController")
@RequestMapping("/admin/home-link")
public class HomeLinkController {
    private static final Logger LOGGER = LoggerFactory.getLogger(HomeLinkController.class);

    private static final String VIEW_INDEX = "/admin/home-link/home-link-index";
    private static final String VIEW_EDIT = "/admin/home-link/home-link-update";
    private static final String VIEW_ADD = "/admin/home-link/home-link-add";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource(name = "homeLinkService")
    HomeLinkService homeLinkService;
    @Resource
    DepartmentService departmentService;

    /** 停用選項 */
    private Map<String, String> disables = null;
    /** 類別選項 */
    private Map<String, String> types = null;

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == disables) {
            disables = new LinkedHashMap<>();
            disables.put("true", "是");
        }
        return disables;
    }

    @ModelAttribute("types")
    public Map<String, String> getTypes() {
        if (null == types) {
            types = new LinkedHashMap<>();
            for (int i = 0; i < HomeLinkType.values().length; i++) {
                types.put(HomeLinkType.values()[i].toString(), HomeLinkType.values()[i].toString());
            }
        }
        return types;
    }

    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(
        @ModelAttribute("queryContext") QueryContext queryContext,
        HomeLink homeLink,
        Model model) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        // 自己單位只能查到單位下的資料
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        queryContext.getConditions().put("ge-depart.left", helper.getDepartmentLeft().toString());
        queryContext.getConditions().put("le-depart.left", helper.getDepartmentRight().toString());

        // 預設排序
        if (StringUtils.isEmpty(queryContext.getSorts().get("sort"))) {
            Map<String, String> conditions = new HashMap<>();
            conditions.put("sort", "asc");
            queryContext.setSorts(conditions);
        }

        Page<HomeLink> page = homeLinkService.queryAll(queryContext);
        model.addAttribute("page", page);
        model.addAttribute("homeLink", homeLink);

        return VIEW_INDEX;
    }

    @RequestMapping(value = UrlPattern.EDIT, method = RequestMethod.GET)
    public String edit(HomeLink homeLink, Model model) {
        model.addAttribute("homeLink", homeLinkService.findOne(homeLink.getId()));

        return VIEW_EDIT;
    }

    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    public String update(@Valid HomeLink homeLink, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("homeLink", homeLink);
            return edit(homeLink, model);
        }
        homeLinkService.update(homeLink);
        return REDIRECT_INDEX;
    }

    @RequestMapping(value = UrlPattern.ADD, method = RequestMethod.GET)
    public String add(HomeLink homeLink, Model model) {
        model.addAttribute("homeLink", homeLink);

        return VIEW_ADD;
    }

    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    public String save(@Valid @ModelAttribute("homeLink") HomeLink homeLink, BindingResult result) {

        String viewName = REDIRECT_INDEX;
        if (result.hasErrors()) {
            viewName = VIEW_ADD;
        } else {
            homeLinkService.save(homeLink);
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
        HomeLink target = homeLinkService.delete(id);
        return target != null;
    }

    @RequestMapping(UrlPattern.EXPORT)
    public void export(
        @ModelAttribute("queryContext") QueryContext queryContext,
        HttpServletResponse response) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        queryContext.getConditions().put("ge-depart.left", helper.getDepartmentLeft().toString());
        queryContext.getConditions().put("le-depart.left", helper.getDepartmentRight().toString());

        try (InputStream excelTemplate = CountryCodeController.class
            .getResourceAsStream("/jxls/home-link.xlsx")) {
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader("Content-Disposition", "attachment;filename=home-link.xlsx");
            try (OutputStream output = response.getOutputStream();
                InputStream input = homeLinkService
                    .createListReport(queryContext.getConditions(), excelTemplate)) {
                IOUtils.copy(input, output);
                response.flushBuffer();
            }

        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }
}
