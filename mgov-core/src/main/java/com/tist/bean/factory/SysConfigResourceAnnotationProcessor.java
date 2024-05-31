package com.tist.bean.factory;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;
import org.springframework.util.ReflectionUtils.FieldCallback;

import com.tist.bean.factory.callback.SysConfigResourceFieldCallback;
import com.tist.service.SysConfigService;

/**
 * 實現SysConfigResource的注入
 * 
 * @author Franky
 * @see http://www.baeldung.com/spring-annotation-bean-pre-processor
 */
@Component
public class SysConfigResourceAnnotationProcessor implements BeanPostProcessor {

    @Autowired
    private SysConfigService sysConfigService;

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName)
        throws BeansException {
        return bean;
    }

    @Override
    public Object postProcessBeforeInitialization(Object bean, String beanName)
        throws BeansException {
        scanDataAccessAnnotation(bean, beanName);
        return bean;
    }

    protected void scanDataAccessAnnotation(Object bean, String beanName) {
        this.configureFieldInjection(bean);
    }

    private void configureFieldInjection(Object bean) {
        Class<?> managedBeanClass = bean.getClass();
        FieldCallback fieldCallback = new SysConfigResourceFieldCallback(sysConfigService,
            bean);
        ReflectionUtils.doWithFields(managedBeanClass, fieldCallback);
    }

}
