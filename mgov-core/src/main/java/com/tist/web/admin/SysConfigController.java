package com.tist.web.admin;

import javax.annotation.Resource;
import javax.validation.Valid;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.constant.UrlPattern;
import com.tist.domain.FileAttach;
import com.tist.domain.SysConfig;
import com.tist.service.SysConfigImportService;
import com.tist.service.SysConfigService;

/**
 * 參數管理
 * 
 * @author Andy
 */
@Controller("com.tist.web.admin.SysConfigController")
@RequestMapping("/admin/sys-config")
public class SysConfigController {

    private static final String VIEW_IMPORT = "admin/sys-config/sys-config-import";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource(name = "sysConfigService")
    private SysConfigService sysConfigService;

    @Resource(name = "sysConfigImportService")
    private SysConfigImportService sysConfigImportService;

    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(SysConfig config, Model model) {
        model.addAttribute("config", config);
        model.addAttribute("configs",
            sysConfigService.findByParentIsNullOrderBySortAsc());
        return "admin/sys-config/sys-config-index";
    }

    @RequestMapping(value = "update", method = RequestMethod.POST)
    public String update(@Valid SysConfig config, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("bindingResult", result);
            return index(config, model);
        }
        sysConfigService.save(config);

        return REDIRECT_INDEX;
    }

    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    public String add(@Valid SysConfig config, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("bindingResult", result);
            return index(config, model);
        }
        if (StringUtils.isEmpty(config.getParent().getId())) {
            config.setParent(null);
        }
        sysConfigService.save(config);

        return REDIRECT_INDEX;
    }

    @RequestMapping(value = "/delete", method = RequestMethod.POST)
    public String delete(SysConfig config) {
        sysConfigService.delete(config.getId());
        return REDIRECT_INDEX;
    }

    /**
     * 取得單筆資料
     * 
     * @param entity
     * @return
     */
    @RequestMapping(value = "/getOne", method = RequestMethod.POST)
    @ResponseBody
    public SysConfig getOne(SysConfig entity) {
        return sysConfigService.findOne(entity.getId());
    }

    @GetMapping(UrlPattern.IMPORT)
    public String showImport(Model model) {
        model.addAttribute("file", new FileAttach());
        return VIEW_IMPORT;
    }

    @PostMapping(UrlPattern.IMPORT)
    public String importFile(@ModelAttribute("file") FileAttach file, Model model) {
        sysConfigImportService.importFile(file.getFile());
        return VIEW_IMPORT;
    }
}
