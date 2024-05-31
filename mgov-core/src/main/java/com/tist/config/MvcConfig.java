package com.tist.config;

import javax.annotation.Resource;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.format.FormatterRegistry;
import org.springframework.validation.Validator;
import org.springframework.validation.beanvalidation.LocalValidatorFactoryBean;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

import com.tist.web.convert.LocalDateConverter;
import com.tist.web.convert.LocalDateTimeConverter;
import com.tist.web.convert.StringToEncodableConverterFactory;
import com.tist.web.interceptor.AdminCommonInterceptor;

/**
 * Spring MVC相關設定
 * 
 * @author Franky
 */
@Configuration
public class MvcConfig extends WebMvcConfigurerAdapter {

    @Resource
    private MessageSource messageSource;

    /**
     * 註冊自訂的Type Converter，目前設定
     */
    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(new LocalDateConverter());
        registry.addConverter(new LocalDateTimeConverter());
        registry.addConverterFactory(new StringToEncodableConverterFactory());
    }

    /**
     * 設定首頁
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("forward:home/index");
        registry.addViewController("/security/session/timeout")
            .setViewName("/security/session-timeout");
        registry.addViewController("/security/invalid/csrf")
            .setViewName("/security/invalid-csrf");
        registry.addViewController("/security/access/denied")
            .setViewName("/security/access-denied");
        registry.setOrder(Ordered.HIGHEST_PRECEDENCE);
    }

    /**
     * 設定欄位驗證的訊息來源，目的是改寫掉原本的英文訊息，如果是要走國際化大概還得從messageSource下手
     */
    @Override
    public Validator getValidator() {
        LocalValidatorFactoryBean factory = new LocalValidatorFactoryBean();
        factory.setValidationMessageSource(messageSource);
        return factory;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(adminCommonInterceptor()).addPathPatterns("/admin/**");
    }

    /**
     * 設定AdminCommonInterceptor
     * 
     * @return
     */
    @Bean
    public AdminCommonInterceptor adminCommonInterceptor() {
        return new AdminCommonInterceptor();
    }

}
