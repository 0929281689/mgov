package com.tist.bean.factory.callback;

import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.util.ReflectionUtils;
import org.springframework.util.ReflectionUtils.FieldCallback;

import com.tist.annotation.EncodableResource;
import com.tist.util.Encodable;

/**
 * 掃描到有field使用EncodableResource時注入對應的子代碼
 * 
 * @author Franky
 */
public class EncodableResourceFieldCallback implements FieldCallback {

    private Object bean;

    public EncodableResourceFieldCallback(Object bean) {
        this.bean = bean;
    }

    @Override
    public void doWith(Field field) throws IllegalAccessException {
        if (!field.isAnnotationPresent(EncodableResource.class)) {
            return;
        }
        ReflectionUtils.makeAccessible(field);
        EncodableResource config = field.getAnnotation(EncodableResource.class);
        Class<?> type = field.getType();
        if (type.equals(Map.class) && Encodable.class.isAssignableFrom(config.value())) {
            Map<String, Object> map = new LinkedHashMap<>();
            for (Object item : config.value().getEnumConstants()) {
                map.put(item.toString(), item);
            }
            field.set(bean, map);
        }
    }

}
