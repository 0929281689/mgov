package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.HomeLinkType;

/**
 * 前台相關連結類型
 * 
 * @author Franky
 *
 */
@Converter(autoApply = true)
public class HomeLinkTypeConverter extends EncodableAttributeConverter<HomeLinkType> {

    /**
     * 設定前台相關連結類別
     */
    public HomeLinkTypeConverter() {
        super(HomeLinkType.class);
    }
}
