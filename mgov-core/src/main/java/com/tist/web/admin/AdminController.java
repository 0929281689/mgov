package com.tist.web.admin;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Optional;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tist.bean.sso.HeterogeneousSystem;
import com.tist.config.TistAdminConfig;
import com.tist.constant.UrlPattern;
import com.tist.security.SecurityContext;
import com.tist.util.CryptUtils;

/**
 * 後台主畫面
 * 
 * @author Franky
 *
 */
@Controller("adminAdminController")
@RequestMapping("/admin")
public class AdminController {

    private static final String VIEW_INDEX = "/admin/index";
    private static final String VIEW_LOGIN = "/admin/login";
    private static final String REDIRECT_INDEX = "redirect:/admin/index";

    @Resource
    private TistAdminConfig config;

    /**
     * 預設畫面
     * 
     * @return
     */
    @RequestMapping({ UrlPattern.EMPTY, "/" })
    public String home() {
        return REDIRECT_INDEX;
    }

    /**
     * 登錄成功後預設畫面
     * 
     * @param model
     * @return
     */
    @RequestMapping(UrlPattern.INDEX)
    public String index() {
        return VIEW_INDEX;
    }

    /**
     * 登錄畫面
     * 
     * @return
     */
    @RequestMapping(UrlPattern.LOGIN)
    public String login() {
        return VIEW_LOGIN;
    }

    /**
     * 轉址到其他系統
     * 
     * @param key
     * @return
     * @throws UnsupportedEncodingException
     */
    @RequestMapping(UrlPattern.SSO)
    public String sso(@PathVariable("key") String key) throws UnsupportedEncodingException {
        String viewName = "redirect:";
        // 有偵測到異質系統的特殊參數，則改轉址到異質系統
        Optional<String> url = config
            .getHeterogeneousSystems()
            .stream()
            .filter(system -> StringUtils.equals(key, system.getId()))
            .map(HeterogeneousSystem::getUrl)
            .findFirst();
        if (url.isPresent()) {
            String encodedkey = URLEncoder
                .encode(CryptUtils.encryptWithSalt(SecurityContext.getUserId()), "UTF-8");
            viewName += String.format(url.get(), encodedkey);
        } else {
            viewName += "../index";
        }
        return viewName;
    }
}
