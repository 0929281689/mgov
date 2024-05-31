package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.Gender;

/**
 * 性別
 * 
 * @author Franky
 *
 */
@Converter(autoApply = true)
public class GenderConverter extends EncodableAttributeConverter<Gender> {

    /**
     * 設定性別類別
     */
    public GenderConverter() {
        super(Gender.class);
    }
}
