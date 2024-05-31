package com.tist.service.impl;

import javax.annotation.Resource;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Component;

import com.tist.service.LocaleMessageService;

/**
 * i18n訊息處理實作
 * 
 * @author Franky
 *
 */
@Component("localeMessageService")
public class LocaleMessageServiceImpl implements LocaleMessageService {

    @Resource
    private MessageSource messageSource;

    @Override
    public String getMessage(String id) {
        return messageSource.getMessage(id, null, LocaleContextHolder.getLocale());
    }

}
