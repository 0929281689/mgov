package com.tist.web.convert;

import java.time.LocalDate;

import org.springframework.core.convert.converter.Converter;

import com.tist.util.DateUtils;

/**
 * 將字串轉為LocalDate
 * 
 * @author Franky
 */
public class LocalDateConverter implements Converter<String, LocalDate> {

    @Override
    public LocalDate convert(String input) {
        return DateUtils.parseLocalDate(input);
    }

}
