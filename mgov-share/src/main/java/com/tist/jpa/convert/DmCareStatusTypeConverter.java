package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.DmCareStatusType;

/**
 * 照顧負荷狀況代碼轉換
 * 
 * @author Franky
 */
@Converter(autoApply = true)
public class DmCareStatusTypeConverter extends EncodableAttributeConverter<DmCareStatusType> {

    public DmCareStatusTypeConverter() {
        super(DmCareStatusType.class);
    }
}
