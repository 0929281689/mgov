package com.tist.web.admin;

import java.util.Collections;
import java.util.Map;

import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Value;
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

import com.tist.annotation.EncodableResource;
import com.tist.annotation.SysConfigResource;
import com.tist.bean.QueryContext;
import com.tist.constant.MainConfig;
import com.tist.constant.UrlPattern;
import com.tist.domain.AppDmNotice;
import com.tist.domain.CripLevelType;
import com.tist.service.AppDmNoticeService;
import com.tist.service.AppDmService;
import com.tist.service.CountryCodeService;

/**
 * 身心障礙手冊換證通知清冊查詢
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.AppDmNoticeController")
@RequestMapping("/admin/app-dm-notice")
public class AppDmNoticeController {

    private static final String VIEW_INDEX = "/admin/app-dm-notice/app-dm-notice-index";
    private static final String VIEW_INPUT = "/admin/app-dm-notice/app-dm-notice-input";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Value("${mgov.city-code}")
    private String cityCode;

    @SysConfigResource(MainConfig.GRDS3_B1_CRIPTYPE)
    private Map<String, String> cripTypes;

    @EncodableResource(CripLevelType.class)
    private Map<String, CripLevelType> cripLevels;

    private Map<String, String> towns = Collections.emptyMap();

    @Resource
    private AppDmNoticeService appDmNoticeService;

    @Resource
    private AppDmService appDmService;

    @Resource
    private CountryCodeService countryCodeService;

    @ModelAttribute("towns")
    private Map<String, String> getTowns() {
        if (towns.isEmpty())
            towns = countryCodeService.findMapByParentCode(cityCode);

        return towns;
    }

    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        Page<AppDmNotice> page = appDmNoticeService.queryAll(queryContext);
        model.addAttribute("page", page);

        return VIEW_INDEX;
    }

    @GetMapping(UrlPattern.EDIT)
    public String edit(@PathVariable("id") String id, Model model) {
        model.addAttribute("main", appDmNoticeService.findOne(id));
        return VIEW_INPUT;
    }

    @PostMapping(UrlPattern.UPDATE)
    public String update(@ModelAttribute("main") AppDmNotice main, BindingResult result) {
        if (result.hasErrors()) {
            return VIEW_INPUT;
        }
        AppDmNotice notice = appDmNoticeService.update(main);
        appDmService.createByNotice(notice);

        return REDIRECT_INDEX;
    }

    @GetMapping(UrlPattern.DELETE)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        AppDmNotice target = appDmNoticeService.delete(id);
        return target != null;
    }

    @ModelAttribute("cripTypes")
    public Map<String, String> getCripTypes() {
        return cripTypes;
    }

    @ModelAttribute("cripLevels")
    public Map<String, CripLevelType> getCripLevels() {
        return cripLevels;
    }

}
