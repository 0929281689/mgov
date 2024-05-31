package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.CountryType;

/**
 * 行政區域類別
 * 
 * @author Franky
 *
 */
@Converter(autoApply = true)
public class CountryTypeConverter extends EncodableAttributeConverter<CountryType> {

    /**
     * 設定行政區域類別
     */
    public CountryTypeConverter() {
        super(CountryType.class);
    }
}
