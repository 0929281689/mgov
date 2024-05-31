package com.tist.jpa.convert;

import javax.persistence.AttributeConverter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tist.util.Encodable;
import com.tist.util.EnumUtils;

/**
 * 將可編碼的列舉轉換成字串
 * 
 * @author Franky
 *
 * @param <T>
 */
public abstract class EncodableAttributeConverter<T extends Enum<T> & Encodable>
    implements AttributeConverter<T, String> {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(EncodableAttributeConverter.class);

    private Class<T> clazz;

    /**
     * 設定Enum的Class
     * 
     * @param clazz
     */
    public EncodableAttributeConverter(Class<T> clazz) {
        this.clazz = clazz;
    }

    @Override
    public String convertToDatabaseColumn(T enumField) {
        return (enumField != null) ? enumField.getCode() : null;
    }

    @Override
    public T convertToEntityAttribute(String sqlField) {
        T type = null;
        try {
            type = EnumUtils.getValueOf(clazz, sqlField);
        } catch (Exception e) {
            LOGGER.debug(e.getLocalizedMessage(), e);
        }
        return type;
    }

}
