package com.tist.jpa.convert;

import javax.persistence.Converter;

import com.tist.domain.DepartmentType;

/**
 * 單位類別
 * 
 * @author Franky
 *
 */
@Converter(autoApply = true)
public class DepartmentTypeConverter extends EncodableAttributeConverter<DepartmentType> {

    /**
     * 設定單位類別
     */
    public DepartmentTypeConverter() {
        super(DepartmentType.class);
    }
}
