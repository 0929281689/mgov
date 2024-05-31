package com.tist.security.web;

import java.util.List;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.web.util.UrlUtils;
import org.springframework.security.web.util.matcher.RequestMatcher;

/**
 * Request Matcher
 * 
 * @author MJQ
 */
public class CsrfRequestMatcher implements RequestMatcher {

    private Pattern allowedMethods = Pattern.compile("^(HEAD|TRACE|OPTIONS|GET)$");
    private List<String> excludeUrls;

    public CsrfRequestMatcher(List<String> excludeUrls) {
        this.excludeUrls = excludeUrls;
    }

    @Override
    public boolean matches(HttpServletRequest request) {
        if (excludeUrls.contains(UrlUtils.buildRequestUrl(request))) {
            return false;
        }
        return !allowedMethods.matcher(request.getMethod()).matches();
    }

}