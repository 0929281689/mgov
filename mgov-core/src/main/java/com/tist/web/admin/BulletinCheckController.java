package com.tist.web.admin;

import java.util.Map;

import javax.annotation.Resource;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.AppStatus;
import com.tist.domain.Bulletin;
import com.tist.security.SecurityContext;
import com.tist.service.BulletinService;
import com.tist.util.AuthorityHelper;
import com.tist.util.EnumUtils;

/**
 * 公告資訊審核
 * @author Andy
 *
 */
@Controller("adminBulletinCheckController")
@RequestMapping("/admin/bulletin-check")
public class BulletinCheckController {

	private static final String VIEW_INDEX = "/admin/bulletin-check/bulletin-check-index";
	private static final String VIEW_EDIT = "/admin/bulletin-check/bulletin-check-update";
	private static final String REDIRECT_INDEX = "redirect:index";

	@Resource
	BulletinService bulletinService;

    /** 類別類型 */
    private Map<String, AppStatus> status = null;
    
	@ModelAttribute("status")
    public Map<String, AppStatus> getStatus() {
        if (null == status) {
        	status = EnumUtils.getMap(AppStatus.class);
        }
        return status;
    }
	
	@RequestMapping(value = {UrlPattern.EMPTY, UrlPattern.INDEX})
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
		if (null == queryContext) {
            queryContext = new QueryContext();
        }
		// 自己單位只能查到單位下的資料
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        queryContext.getConditions().put("ge-depart.left", helper.getDepartmentLeft().toString());
        queryContext.getConditions().put("le-depart.left", helper.getDepartmentRight().toString());
        
		Page<Bulletin> page = bulletinService.queryAll(queryContext);
		model.addAttribute("page", page);
		
        return VIEW_INDEX;
    }

	@RequestMapping(value = UrlPattern.EDIT)
    public String edit(Bulletin bulletin, Model model) {
		model.addAttribute("bulletin", bulletinService.findOne(bulletin.getId()));
		
        return VIEW_EDIT;
    }

	@RequestMapping(value = UrlPattern.UPDATE)
    public String update(Bulletin bulletin) {
		Bulletin newBulletin = bulletinService.findOne(bulletin.getId());
		newBulletin.setStatus(bulletin.getStatus());
		bulletinService.save(newBulletin);
        return REDIRECT_INDEX;
    }
	
}
