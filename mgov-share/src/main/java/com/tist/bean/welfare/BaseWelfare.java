package com.tist.bean.welfare;

import java.lang.reflect.Field;

import org.apache.commons.lang3.reflect.FieldUtils;

import com.tist.bean.welfare.exception.InvalidNumberOfFieldsException;

public abstract class BaseWelfare implements FieldFixedOrder {

    @Override
    public final String[] getAllFields() {
        Field[] realFields = FieldUtils.getAllFields(getClass());
        String[] fields = getDefinedFields();
        if (fields.length != realFields.length) {
            throw new InvalidNumberOfFieldsException(
                getClass() + ".getDefinedFields() 提供的欄位數量應該為" + realFields.length);
        }

        return fields;
    }

    protected abstract String[] getDefinedFields();

}
