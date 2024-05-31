package com.tist.freemarker.time;

import java.time.LocalDateTime;

import com.tist.util.DateUtils;

import freemarker.template.TemplateModelException;
import freemarker.template.TemplateScalarModel;

/**
 * 
 * @author Franky
 */
public class LocalDateTimeAdapter implements TemplateScalarModel {

    private LocalDateTime obj;

    private String format;

    /**
     * 
     * @param obj
     */
    public LocalDateTimeAdapter(LocalDateTime obj, String format) {
        this.obj = obj;
        this.format = format;
    }

    @Override
    public String getAsString() throws TemplateModelException {
        return DateUtils.format(obj, format);
    }

}
