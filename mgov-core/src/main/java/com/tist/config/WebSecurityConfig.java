package com.tist.config;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.inject.Inject;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.AccessDecisionVoter;
import org.springframework.security.access.vote.AffirmativeBased;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.security.web.access.intercept.FilterSecurityInterceptor;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.util.matcher.RequestMatcher;

import com.tist.security.web.CsrfRequestMatcher;

/**
 * Web Security Configurer
 * 
 * @author MJQ
 */
@EnableWebSecurity
public class WebSecurityConfig {

    @Configuration
    @Order(1)
    public static class BackWebSecurityConfigurer extends WebSecurityConfigurerAdapter {

        @Inject
        private UserDetailsService userDetailsService;

        @Inject
        private AuthenticationManager authenticationManager;

        @Inject
        private FilterInvocationSecurityMetadataSource securityMetadataSource;

        @Inject
        private AccessDecisionVoter<FilterInvocation> accessDecisionVoter;

        @Resource
        private AccessDeniedHandler customBackAccessDeniedHandler;

        @Inject
        private AuthenticationSuccessHandler authenticationSuccessHandler;

        @Inject
        private AuthenticationFailureHandler authenticationFailureHandler;

        @Override
        public void configure(WebSecurity web) throws Exception {
            web.ignoring().antMatchers("/js/**", "/css/**", "/images/**");
            web.ignoring().antMatchers("/security/**");
        }

        // @formatter:off
        @Override
        protected void configure(HttpSecurity http) throws Exception {
            http
                .antMatcher("/admin/**").authorizeRequests()
                    .anyRequest()
                        .authenticated()
                .and()
                    .formLogin()
                        .loginPage("/admin/login")
                        .permitAll()
                        .loginProcessingUrl("/admin/login/process")
                        .defaultSuccessUrl("/admin/index")
                        .failureUrl("/admin/login")
                        .successHandler(authenticationSuccessHandler)
                        .failureHandler(authenticationFailureHandler)
                .and()
                    .logout()
                        .logoutUrl("/admin/logout")
                        .logoutSuccessUrl("/admin/login")
                .and()
                    .exceptionHandling()
                        .accessDeniedHandler(customBackAccessDeniedHandler)
                .and()
                    .addFilterBefore(filterSecurityInterceptor(), FilterSecurityInterceptor.class);

            http.csrf().requireCsrfProtectionMatcher(requestMatcher());
            http.headers()
                    .frameOptions();
            http.headers().xssProtection().block(true);
        }
        // @formatter:on

        @Override
        protected void configure(AuthenticationManagerBuilder auth) throws Exception {
            auth.userDetailsService(userDetailsService);
        }

        @Bean
        public AffirmativeBased affirmativeBased() {
            List<AccessDecisionVoter<? extends Object>> accessDecisionVoters = new ArrayList<>();
            accessDecisionVoters.add(accessDecisionVoter);
            return new AffirmativeBased(accessDecisionVoters);
        }

        @Bean
        public FilterSecurityInterceptor filterSecurityInterceptor() throws Exception {
            FilterSecurityInterceptor filterSecurityInterceptor = new FilterSecurityInterceptor();
            filterSecurityInterceptor.setAuthenticationManager(authenticationManager);
            filterSecurityInterceptor.setSecurityMetadataSource(securityMetadataSource);
            filterSecurityInterceptor.setAccessDecisionManager(affirmativeBased());
            return filterSecurityInterceptor;
        }

        public RequestMatcher requestMatcher() {
            List<String> excludeUrls = new ArrayList<>();
            excludeUrls.add("/admin/login");
            excludeUrls.add("/admin/login/process");
            excludeUrls.add("/admin/sso");
            RequestMatcher requestMatcher = new CsrfRequestMatcher(excludeUrls);
            return requestMatcher;
        }

    }

    @Configuration
    @Order(2)
    public static class FrontWebSecurityConfigurer extends WebSecurityConfigurerAdapter {

        @Inject
        private UserDetailsService userDetailsService;

        @Resource(name = "customFrontAccessDeniedHandler")
        private AccessDeniedHandler customFrontAccessDeniedHandler;

        @Override
        public void configure(WebSecurity web) throws Exception {
            web.ignoring().antMatchers("/js/**", "/css/**", "/images/**");
            web.ignoring().antMatchers("/security/**");
        }

        // @formatter:off
        @Override
        protected void configure(HttpSecurity http) throws Exception {
            http
                .antMatcher("/home/**")
                    .authorizeRequests()
                .and()
                    .formLogin()
                        .loginPage("/home/member")
                        .permitAll()
                        .loginProcessingUrl("/home/login")
                        .defaultSuccessUrl("/home/index")
                        .failureUrl("/home/member")
                .and()
                    .headers()
                        .frameOptions().sameOrigin()
                .and()
                    .logout()
                        .logoutUrl("/home/logout")
                        .logoutSuccessUrl("/home/index")
                .and()
                    .exceptionHandling()
                        .accessDeniedHandler(customFrontAccessDeniedHandler);

            http
                .csrf()
                    .requireCsrfProtectionMatcher(requestMatcher());
        }
        // @formatter:on

        @Override
        protected void configure(AuthenticationManagerBuilder auth) throws Exception {
            auth.userDetailsService(userDetailsService);
        }

        public RequestMatcher requestMatcher() {
            List<String> excludeUrls = new ArrayList<>();
            excludeUrls.add("/");
            excludeUrls.add("/home");
            excludeUrls.add("/home/index");
            RequestMatcher requestMatcher = new CsrfRequestMatcher(excludeUrls);
            return requestMatcher;
        }

    }

}