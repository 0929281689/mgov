package com.tist.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;

import com.tist.converter.welfare.SocsWelfareToWelfareRecordConverter;
import com.tist.converter.welfare.SwisParentWelfareToWelfareRecordConverter;
import com.tist.converter.welfare.SwisWelfareToWelfareRecordConverter;
import com.tist.converter.ws.icf.AppDcToAppDmConverter;
import com.tist.converter.ws.icf.AppDmToAppDcConverter;
import com.tist.converter.ws.icf.DcReplaceNoticeToAppDmNoticeConverter;
import com.tist.converter.ws.socs.AppRalipdToApplyDataFormConverter;

/**
 * 設定額外的Converter，Converter盡量不要使用Spring Bean，容易在inject的時候互相依賴導致初始化失敗
 * 
 * @author Franky
 */
@Configuration
public class ConverterConfig extends WebMvcConfigurerAdapter {

    @Override
    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(new AppRalipdToApplyDataFormConverter());
        registry.addConverter(new DcReplaceNoticeToAppDmNoticeConverter());
        registry.addConverter(new AppDcToAppDmConverter());
        registry.addConverter(new AppDmToAppDcConverter());
        registry.addConverter(new SwisWelfareToWelfareRecordConverter());
        registry.addConverter(new SocsWelfareToWelfareRecordConverter());
        registry.addConverter(new SwisParentWelfareToWelfareRecordConverter());
    }
}
