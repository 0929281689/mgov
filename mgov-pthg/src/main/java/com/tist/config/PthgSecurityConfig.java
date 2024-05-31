package com.tist.config;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationDetailsSource;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.web.access.AccessDeniedHandler;

import com.tist.security.otp.OtpAuthenticationDetails;

/**
 * 屏東Spring Security設定
 */
@Configuration
@Order(SecurityProperties.ACCESS_OVERRIDE_ORDER)
public class PthgSecurityConfig {

    /**
     * API專用權限控管
     * 
     * @author Franky
     */
    @Configuration
    public static class ApiWebSecurityConfigurer extends WebSecurityConfigurerAdapter {

        @Resource(name = "customFrontAccessDeniedHandler")
        private AccessDeniedHandler customFrontAccessDeniedHandler;

        @Resource(name = "com.tist.security.authentication.PthgAuthenticationProvider")
        private AuthenticationProvider authenticationProvider;

        @Resource
        private AuthenticationDetailsSource<HttpServletRequest, OtpAuthenticationDetails> authenticationDetailsSource;

        @Override
        public void configure(WebSecurity web) throws Exception {
            web.ignoring().antMatchers("/js/**", "/css/**", "/images/**");
            web.ignoring().antMatchers("/security/**");
            web.ignoring().antMatchers("/api/login/otp");
        }

        // @formatter:off
        @Override
        protected void configure(HttpSecurity http) throws Exception {
            http.antMatcher("/api/**").authorizeRequests().anyRequest().authenticated().and()
                .formLogin().loginPage("/api/login/index").permitAll()
                .loginProcessingUrl("/api/login/process").defaultSuccessUrl("/api/login/success")
                .successForwardUrl("/api/login/success").failureUrl("/api/login/fail")
                .authenticationDetailsSource(authenticationDetailsSource).and().exceptionHandling()
                .accessDeniedHandler(customFrontAccessDeniedHandler);

            http.csrf().disable();
        }
        // @formatter:on

        @Override
        protected void configure(AuthenticationManagerBuilder auth) throws Exception {
            auth.authenticationProvider(authenticationProvider);
        }
    }
}
