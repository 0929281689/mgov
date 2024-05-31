package com.tist.web.convert;

import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.ConverterFactory;

import com.tist.util.Encodable;

/**
 * Request type為Encodable 型別轉換
 * 
 * @author Franky
 *
 */
public class StringToEncodableConverterFactory
    implements ConverterFactory<String, Encodable> {

    @Override
    public <T extends Encodable> Converter<String, T> getConverter(Class<T> targetType) {
        return new StringToEncodableConverter<>(targetType);
    }

    private static final class StringToEncodableConverter<T extends Encodable>
        implements Converter<String, T> {

        private Class<T> enumType;

        public StringToEncodableConverter(Class<T> enumType) {
            this.enumType = enumType;
        }

        public T convert(String source) {
            for (T e : enumType.getEnumConstants()) {
                if (e.getCode().equals(source) || e.toString().equals(source)) {
                    return e;
                }
            }
            return null;
        }
    }
}
