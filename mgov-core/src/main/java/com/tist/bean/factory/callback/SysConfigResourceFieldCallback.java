package com.tist.bean.factory.callback;

import java.lang.reflect.Field;
import java.util.Map;

import org.springframework.util.ReflectionUtils;
import org.springframework.util.ReflectionUtils.FieldCallback;

import com.tist.annotation.SysConfigResource;
import com.tist.service.SysConfigService;

/**
 * 掃描到有field使用SysConfigResource時注入對應的子代碼
 * 
 * @author Franky
 */
public class SysConfigResourceFieldCallback implements FieldCallback {

    private SysConfigService sysConfigService;
    private Object bean;

    public SysConfigResourceFieldCallback(SysConfigService sysConfigService,
        Object bean) {
        this.sysConfigService = sysConfigService;
        this.bean = bean;
    }

    @Override
    public void doWith(Field field) throws IllegalAccessException {
        if (!field.isAnnotationPresent(SysConfigResource.class)) {
            return;
        }
        ReflectionUtils.makeAccessible(field);
        Class<?> clazz = field.getType();
        if (clazz.equals(Map.class)) {
            SysConfigResource config = field.getAnnotation(SysConfigResource.class);
            field.set(bean, sysConfigService.findMapByParentNo(config.value()));
        }
    }

}
