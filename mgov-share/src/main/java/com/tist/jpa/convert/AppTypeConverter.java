package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.AppType;

/**
 * 業務類型
 * 
 * @author Franky
 */
@Converter(autoApply = true)
public class AppTypeConverter extends EncodableAttributeConverter<AppType> {

    /**
     * 設定業務類型類別
     */
    public AppTypeConverter() {
        super(AppType.class);
    }
}
