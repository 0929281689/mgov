package com.tist.web.interceptor;

import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;

import com.tist.bean.menu.Menu;
import com.tist.domain.User;
import com.tist.security.SecurityContext;
import com.tist.service.ProgramService;
import com.tist.util.AuthorityHelper;

/**
 * 統一設定後台要共用的設定
 * 
 * @author Franky
 */
public class AdminCommonInterceptor extends HandlerInterceptorAdapter {

    @Resource
    private ProgramService programService;

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
        ModelAndView modelAndView) throws Exception {
        String requestedWith = request.getHeader("X-Requested-With");
        // 只處理傳統post與get有view name
        if (StringUtils.isEmpty(requestedWith) && modelAndView != null) {
            User currentUser = SecurityContext.getUser();
            if (currentUser != null) {
                String url = request.getRequestURI();
                List<Menu> navMenus = programService.findMenus(currentUser, url);
                modelAndView.addObject("navMenus", navMenus);
                modelAndView.addObject("currentUser", currentUser);
                modelAndView.addObject("authorityHelper", new AuthorityHelper(currentUser));
            }
        }
        super.postHandle(request, response, handler, modelAndView);
    }

}
