package com.tist.web.admin;

import java.util.Map;

import javax.annotation.Resource;
import javax.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.annotation.SysConfigResource;
import com.tist.bean.QueryContext;
import com.tist.constant.MainConfig;
import com.tist.constant.UrlPattern;
import com.tist.domain.DaycareAgency;
import com.tist.domain.FileAttach;
import com.tist.service.DaycareAgencyImportService;
import com.tist.service.DaycareAgencyService;
import com.tist.service.LocaleMessageService;

/**
 * 托育養護機構管理，資料來源是中央的資料，最後介接需要傳遞回中央，為了避免資料有落差，禁止異動，只能變更是否已接洽欄位
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.DaycareAgencyController")
@RequestMapping("/admin/daycare-agency")
public class DaycareAgencyController {

    private static final String VIEW_INDEX = "/admin/daycare-agency/daycare-agency-index";
    private static final String VIEW_INPUT = "/admin/daycare-agency/daycare-agency-input";
    private static final String VIEW_IMPORT = "/admin/daycare-agency/daycare-agency-import";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource
    private DaycareAgencyService daycareAgencyService;

    @Resource
    private DaycareAgencyImportService daycareAgencyImportService;

    @Resource
    private LocaleMessageService localeMessageService;

    @SysConfigResource(MainConfig.SOCS_H3_ORGTYPE)
    private Map<String, String> types;

    @SysConfigResource(MainConfig.SOCS_H3_ORGPROPTY)
    private Map<String, String> properties;

    @ModelAttribute(name = "types")
    public Map<String, String> getTypes() {
        return types;
    }

    @ModelAttribute(name = "properties")
    public Map<String, String> getProperties() {
        return properties;
    }

    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(
        @ModelAttribute("queryContext") QueryContext queryContext,
        Model model) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        Page<DaycareAgency> page = daycareAgencyService.queryAll(queryContext);
        model.addAttribute("page", page);

        return VIEW_INDEX;
    }

    @GetMapping(UrlPattern.EDIT)
    public String edit(@PathVariable("id") String id, Model model) {
        model.addAttribute("daycareAgency", daycareAgencyService.findOne(id));
        return VIEW_INPUT;
    }

    @PostMapping(UrlPattern.UPDATE)
    public String update(
        @Valid @ModelAttribute("daycareAgency") DaycareAgency daycareAgency,
        BindingResult result,
        Model model) {
        if (result.hasErrors()) {
            return VIEW_INPUT;
        }
        DaycareAgency target = daycareAgencyService.findOne(daycareAgency.getId());
        target.setConfirmed(daycareAgency.getConfirmed());
        daycareAgencyService.update(target);
        return REDIRECT_INDEX;
    }

    @GetMapping(UrlPattern.ADD)
    public String add(Model model) {
        DaycareAgency daycareAgency = new DaycareAgency();
        model.addAttribute("daycareAgency", daycareAgency);
        return VIEW_INPUT;
    }

    @PostMapping(UrlPattern.SAVE)
    public String save(
        @Valid @ModelAttribute("daycareAgency") DaycareAgency daycareAgency,
        BindingResult bindingResult,
        Model model) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            daycareAgencyService.save(daycareAgency);
        }
        return viewName;
    }

    @GetMapping(UrlPattern.IMPORT)
    public String showImport(Model model) {
        model.addAttribute("file", new FileAttach());
        return VIEW_IMPORT;
    }

    @PostMapping(UrlPattern.IMPORT)
    public String importFile(@ModelAttribute("file") FileAttach file, Model model) {
        daycareAgencyImportService.importFile(file.getFile());
        return VIEW_IMPORT;
    }

    @GetMapping(UrlPattern.DELETE)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        DaycareAgency target = daycareAgencyService.delete(id);
        return target != null;
    }

}
