package com.tist.freemarker.time;

import java.time.LocalDate;

import com.tist.util.DateUtils;

import freemarker.template.TemplateModelException;
import freemarker.template.TemplateScalarModel;

/**
 * 
 * @author Franky
 * @see https://github.com/brightinteractive/spring-boot-webapp-starter
 *
 */
public class LocalDateAdapter implements TemplateScalarModel {

    private final LocalDate obj;
    private String format;

    public LocalDateAdapter(LocalDate obj, String format) {
        this.obj = obj;
        this.format = format;
    }

    @Override
    public String getAsString() throws TemplateModelException {
        if (obj == null) {
            return null;
        }
        return DateUtils.format(obj, format);
    }
}
