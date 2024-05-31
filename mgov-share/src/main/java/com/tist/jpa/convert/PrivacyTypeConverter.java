package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.PrivacyType;

/**
 * 個資類型
 * 
 * @author Franky
 */
@Converter(autoApply = true)
public class PrivacyTypeConverter extends EncodableAttributeConverter<PrivacyType> {

    public PrivacyTypeConverter() {
        super(PrivacyType.class);
    }

}
