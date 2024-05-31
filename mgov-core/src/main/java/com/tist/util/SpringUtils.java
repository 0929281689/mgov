package com.tist.util;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * 
 * @author Franky
 *
 */
@Component
public class SpringUtils implements ApplicationContextAware {

    private static ApplicationContext context;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext)
        throws BeansException {
        setContext(applicationContext);
    }

    private static void setContext(ApplicationContext context) {
        SpringUtils.context = context;
    }

    /**
     * 取得指定id的Spring Bean
     * 
     * @param id
     * @return
     */
    public static Object getBean(String id) {
        if (context != null) {
            return context.getBean(id);
        }
        return null;
    }

    /**
     * 取得指定類別的Spring Bean
     * 
     * @param clazz
     * @return
     */
    public static <T> T getBean(Class<T> clazz) {
        if (context != null) {
            return context.getBean(clazz);
        }
        return null;
    }

}
