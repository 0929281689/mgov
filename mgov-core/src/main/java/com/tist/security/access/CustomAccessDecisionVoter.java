package com.tist.security.access;

import java.util.Collection;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDecisionVoter;
import org.springframework.security.access.ConfigAttribute;
import org.springframework.security.access.SecurityConfig;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.FilterInvocation;
import org.springframework.stereotype.Component;

/**
 * Access Decision Voter
 * 
 * @author MJQ
 */
@Component
public class CustomAccessDecisionVoter implements AccessDecisionVoter<FilterInvocation> {

    private static final Logger LOGGER = LoggerFactory.getLogger(CustomAccessDecisionVoter.class);

    @Override
    public boolean supports(ConfigAttribute configAttribute) {
        return configAttribute instanceof SecurityConfig;
    }

    @Override
    public boolean supports(Class<?> clazz) {
        return clazz != null && clazz.isAssignableFrom(FilterInvocation.class);
    }

    @Override
    public int vote(
        Authentication authentication,
        FilterInvocation filterInvocation,
        Collection<ConfigAttribute> configAttributes) {
        for (ConfigAttribute configAttribute : configAttributes) {
            for (GrantedAuthority grantedAuthority : authentication.getAuthorities()) {
                if (configAttribute.getAttribute()
                    .equalsIgnoreCase(grantedAuthority.getAuthority())) {
                    LOGGER.info("ACCESS_GRANTED(" + filterInvocation.getRequestUrl() + ")");
                    return AccessDecisionVoter.ACCESS_GRANTED;
                }
            }
        }
        LOGGER.info("ACCESS_DENIED(" + filterInvocation.getRequestUrl() + ")");
        return AccessDecisionVoter.ACCESS_DENIED;
    }

}