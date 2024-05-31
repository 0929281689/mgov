package com.tist.security.access;

import java.io.IOException;
import java.net.URLEncoder;
import java.util.Optional;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import com.tist.bean.sso.HeterogeneousSystem;
import com.tist.config.TistAdminConfig;
import com.tist.security.SecurityContext;
import com.tist.util.CryptUtils;

/**
 * 登入成功後的處理
 * 
 * @author Franky
 * 
 */
@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Resource
    private TistAdminConfig config;

    @Override
    public void onAuthenticationSuccess(
        HttpServletRequest request,
        HttpServletResponse response,
        Authentication auth) throws IOException, ServletException {

        // 有偵測到異質系統的特殊參數，則改轉址到異質系統
        Optional<String> url = config
            .getHeterogeneousSystems()
            .stream()
            .filter(system -> request.getParameterMap().containsKey(system.getId()))
            .map(HeterogeneousSystem::getUrl)
            .findFirst();
        if (url.isPresent()) {
            String key = URLEncoder
                .encode(CryptUtils.encryptWithSalt(SecurityContext.getUserId()), "UTF-8");
            response.sendRedirect(String.format(url.get(), key));
        } else {
            response.sendRedirect(request.getContextPath() + config.getLoginSuccessUrl());
        }

    }

}
