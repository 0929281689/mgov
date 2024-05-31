package com.tist.web.convert;

import java.time.LocalDateTime;

import org.springframework.core.convert.converter.Converter;

import com.tist.util.DateUtils;

/**
 * 將字串轉為LocalDateTime
 * 
 * @author Franky
 */
public class LocalDateTimeConverter implements Converter<String, LocalDateTime> {

    @Override
    public LocalDateTime convert(String input) {
        return DateUtils.parseLocalDateTime(input);
    }

}
