package com.tist.web.admin;

import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.tist.constant.UrlPattern;
import com.tist.domain.PublicServant;
import com.tist.security.SecurityContext;
import com.tist.service.PublicServantService;

/**
 * 
 * @author Tim
 *
 */
@Controller("com.tist.web.admin.PublicServantProfileController")
@RequestMapping("/admin/public-servant-profile")
public class PublicServantProfileController {
    private static final String VIEW_EDIT = "/admin/public-servant-profile/public-servant-profile-update";

    @Resource
    PublicServantService publicServantService;

    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.UPDATE }, method = RequestMethod.GET)
    public String update(PublicServant publicServant, Model model) {
        model.addAttribute("publicServant",
            publicServantService.findOne(SecurityContext.getUser().getId()));
        return VIEW_EDIT;
    }

    @RequestMapping(value = { UrlPattern.UPDATE }, method = RequestMethod.POST)
    public String doUpdate(PublicServant publicServant, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return update(publicServant, model);
        }
        publicServant.setUserId(SecurityContext.getUserId());
        publicServant.setRoles(SecurityContext.getUser().getRoles());
        publicServant.setDepartment(SecurityContext.getUser().getDepartment());
        publicServantService.update(publicServant);
        return update(publicServant, model);
    }
}
