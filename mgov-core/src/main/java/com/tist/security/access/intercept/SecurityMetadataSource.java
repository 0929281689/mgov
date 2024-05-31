package com.tist.security.access.intercept;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.access.SecurityConfig;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.security.web.util.UrlUtils;
import org.springframework.security.web.util.matcher.RegexRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.stereotype.Component;

import com.tist.bean.SimpleRule;
import com.tist.repository.RoleRepository;
import com.tist.security.constant.BaseResource;
import com.tist.service.AccessRuleService;
import com.tist.service.ProgramService;

/**
 * Security Metadata Source
 * 
 * @author MJQ
 */
@Component
public class SecurityMetadataSource implements FilterInvocationSecurityMetadataSource {

    private static final Logger LOGGER = LoggerFactory.getLogger(SecurityMetadataSource.class);

    @Inject
    private RoleRepository roleRepository;

    @Inject
    private ProgramService programService;

    @Inject
    private AccessRuleService accessRuleService;

    private static Map<String, Collection<ConfigAttribute>> resourceToRole;
    private static Map<String, RegexRequestMatcher> resourceRequestMatchers;
    static {
        resourceToRole = new ConcurrentHashMap<>();
        resourceRequestMatchers = new ConcurrentHashMap<>();
    }

    public SecurityMetadataSource() {
    }

    /**
     * Load Resource
     */
    @PostConstruct
    private void loadResource() {
        loadBaseResource();
        loadFunctionResource();
    }

    /**
     * Load Base Resource
     */
    private void loadBaseResource() {
        List<String> roleNos = roleRepository.findActiveRoleNos();
        for (BaseResource baseResource : BaseResource.values()) {
            resourceToRole.put(
                baseResource.getUrl(),
                SecurityConfig.createList(roleNos.stream().toArray(String[]::new)));
            resourceRequestMatchers
                .put(baseResource.getUrl(), new RegexRequestMatcher(baseResource.getUrl(), null));
        }

        LOGGER.info("Loading Base Resource");
    }

    /**
     * Load Function Resource
     */
    private void loadFunctionResource() {
        // All Protected Resource
        List<String> urlPatterns = programService.findActiveUrlPatterns();
        urlPatterns.forEach(urlPattern -> {
            resourceToRole.put(urlPattern, SecurityConfig.createList("ROLE_NONE"));
            resourceRequestMatchers.put(urlPattern, new RegexRequestMatcher(urlPattern, null));
        });

        // Role Protected Resource
        List<SimpleRule> rules = accessRuleService.findAllSimpleRules();

        rules.forEach(rule -> {
            if (resourceToRole.containsKey(rule.getUrlPattern())) {
                resourceToRole.get(rule.getUrlPattern()).add(new SecurityConfig(rule.getRole()));
            }
        });

        LOGGER.info("Loading Function Resource");
    }

    @Override
    public Collection<ConfigAttribute> getAttributes(Object object)
        throws IllegalArgumentException {
        if (object instanceof FilterInvocation) {
            RequestMatcher requestMatcher;
            HttpServletRequest request = ((FilterInvocation) object).getRequest();

            // web.ignoring().antMatchers("/js/**", "/css/**", "/images/**") is
            // not working.
            if (UrlUtils.buildRequestUrl(request).matches("^/(js|css|images)/.*$")) {
                return null;
            }
            // web.ignoring().antMatchers("/security/**"") is not working.
            if (UrlUtils.buildRequestUrl(request).matches("^/security/.*$")) {
                return null;
            }

            for (Entry<String, Collection<ConfigAttribute>> entry : resourceToRole.entrySet()) {
                requestMatcher = resourceRequestMatchers.get(entry.getKey());
                if (requestMatcher.matches(request)) {
                    return entry.getValue();
                }
            }
        }
        return null;
    }

    @Override
    public Collection<ConfigAttribute> getAllConfigAttributes() {
        return null;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return FilterInvocation.class.isAssignableFrom(clazz);
    }

    /**
     * Reload Resource
     */
    public void reloadResource() {
        resourceToRole.clear();
        resourceRequestMatchers.clear();
        loadResource();
    }

}