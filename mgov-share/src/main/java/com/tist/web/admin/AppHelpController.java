package com.tist.web.admin;

import java.util.Objects;

import javax.annotation.Resource;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.AppHelp;
import com.tist.service.AppHelpService;

@Controller("com.tist.web.admin.AppHelpController")
@RequestMapping("/admin/app-help")
public class AppHelpController {
    public static final String VIEW_INDEX = "/admin/app-help/app-help-index";

    @Resource
    private AppHelpService service;

    @RequestMapping(
        value = { UrlPattern.EMPTY, UrlPattern.INDEX },
        method = { RequestMethod.GET, RequestMethod.POST })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        QueryContext context = Objects.isNull(queryContext) ? new QueryContext() : queryContext;
        Page<AppHelp> page = service.queryAll(context);

        model.addAttribute("page", page);

        return VIEW_INDEX;
    }
}
