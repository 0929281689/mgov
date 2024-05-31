package com.tist.web.admin;

import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import com.tist.constant.UrlPattern;
import com.tist.domain.User;
import com.tist.security.SecurityContext;
import com.tist.service.UserService;

/**
 * 個人資料修改
 * @author Andy
 */
@Controller("adminProfileController")
@RequestMapping("/admin/profile")
public class ProfileController {
	
	private static final String VIEW_EDIT = "/admin/profile/profile-update";
	
	@Resource
	UserService userService;
	
	@RequestMapping(value = {UrlPattern.EMPTY, UrlPattern.UPDATE}, method = RequestMethod.GET)
    public String update(User user, Model model) {
		model.addAttribute("user", userService.findOne(SecurityContext.getUser().getId()));
        return VIEW_EDIT;
    }

	@RequestMapping(value = {UrlPattern.UPDATE}, method = RequestMethod.POST)
	public String doUpdate(User user, 
			BindingResult result, Model model) {
		if (result.hasErrors()) {
	        return update(user, model);
		}
		user.setUserId(SecurityContext.getUserId());
		user.setRoles(SecurityContext.getUser().getRoles());
		user.setDepartment(SecurityContext.getUser().getDepartment());
		userService.update(user);
        return update(user, model);
    }
}
