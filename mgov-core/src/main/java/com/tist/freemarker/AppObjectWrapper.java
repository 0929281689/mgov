package com.tist.freemarker;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.tist.freemarker.time.LocalDateAdapter;
import com.tist.freemarker.time.LocalDateTimeAdapter;

import freemarker.template.DefaultObjectWrapper;
import freemarker.template.TemplateModel;
import freemarker.template.TemplateModelException;
import freemarker.template.Version;

/**
 * 
 * @author Franky
 * @see https://github.com/brightinteractive/spring-boot-webapp-starter
 */
public class AppObjectWrapper extends DefaultObjectWrapper {

    /** 日期格式 */
    private String dateFormat;

    /** 日期含時間格式 */
    private String dateTimeFormat;

    /**
     * 設定freemarker版本號
     * 
     * @param version
     */
    public AppObjectWrapper(Version version, String dateFormat, String dateTimeFormat) {
        super(version);
        this.dateFormat = dateFormat;
        this.dateTimeFormat = dateTimeFormat;
    }

    @Override
    protected TemplateModel handleUnknownType(Object obj) throws TemplateModelException {
        if (obj instanceof LocalDate) {
            return new LocalDateAdapter((LocalDate) obj, dateFormat);
        } else if (obj instanceof LocalDateTime) {
            return new LocalDateTimeAdapter((LocalDateTime) obj, dateTimeFormat);
        }

        return super.handleUnknownType(obj);
    }
}
