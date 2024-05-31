package com.tist.web.api;

import java.util.LinkedHashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.security.web.WebAttributes;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tist.bean.api.OtpResult;
import com.tist.constant.UrlPattern;
import com.tist.domain.User;
import com.tist.security.SecurityContext;
import com.tist.service.AuthenticateService;

/**
 * 登錄相關處理
 * 
 * @author Franky
 *
 */
@RestController("com.tist.web.api.LoginController")
@RequestMapping("/api/login")
public class LoginController {

    private static final String REQUIRE_AUTHENTICATION = "require authentication";
    @Resource
    private AuthenticateService authenticateService;

    @GetMapping(UrlPattern.INDEX)
    public String index() {
        return REQUIRE_AUTHENTICATION;
    }

    /**
     * 索取 OTP
     * 
     * @param userId
     * @return
     */
    @PostMapping("otp")
    public OtpResult oneTimePassword(
        @RequestParam("username") String username,
        @RequestParam("password") String password) {
        return authenticateService.createOtp(username, password);
    }

    @RequestMapping("success")
    public Map<String, String> success() {
        User user = SecurityContext.getUser();
        Map<String, String> map = new LinkedHashMap<>();
        map.put("id", user.getId());
        map.put("name", user.getName());
        map.put("userId", user.getUserId());
        map.put("email", user.getEmail());
        return map;
    }

    @RequestMapping("fail")
    public String fail(HttpServletRequest request) {
        Object lastException = request
            .getSession()
            .getAttribute(WebAttributes.AUTHENTICATION_EXCEPTION);

        String errorMessage = "";

        if (lastException instanceof Exception) {
            errorMessage = ((Exception) lastException).getLocalizedMessage();
        }
        return errorMessage;
    }
}
