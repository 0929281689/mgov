package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.LiveType;

/**
 * 轉換居住狀況
 * 
 * @author Franky
 */
@Converter(autoApply = true)
public class LiveTypeConverter extends EncodableAttributeConverter<LiveType> {

    public LiveTypeConverter() {
        super(LiveType.class);
    }
}
