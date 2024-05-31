package com.tist.util;

import java.io.Serializable;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.commons.beanutils.BeanUtilsBean;
import org.apache.commons.beanutils.PropertyUtils;
import org.apache.commons.lang.reflect.MethodUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.BeanWrapper;
import org.springframework.beans.BeanWrapperImpl;

import com.tist.service.CountryCodeService;
import com.tist.service.CrudService;

/**
 * 
 * @author Franky
 * @see <a href=
 *      "http://stackoverflow.com/questions/5079458/copy-specific-fields-by-using-beanutils-copyproperties">
 *      Copy specific fields by using BeanUtils.copyProperties</a>
 */
public class BeanTool {

    private static final Logger LOGGER = LoggerFactory.getLogger(BeanTool.class);

    private static final BeanUtilsBean NULL_AWARE_UTILS_BEAN = new NullAwareBeanUtilsBean();

    private BeanTool() {

    }

    /**
     * 複製指定屬性
     * 
     * @param source
     * @param target
     * @param properties
     */
    public static void copyBeanProperties(
        final Object source,
        final Object target,
        final Iterable<String> properties) {

        final BeanWrapper src = new BeanWrapperImpl(source);
        final BeanWrapper trg = new BeanWrapperImpl(target);

        for (final String propertyName : properties) {
            trg.setPropertyValue(propertyName, src.getPropertyValue(propertyName));
        }

    }

    /**
     * 複製屬性
     * 
     * @param source
     * @param target
     * @param properties
     *            key存放來源屬性名稱,value存放目標屬性名稱
     */
    public static void copyBeanProperties(
        final Object source,
        final Object target,
        final Map<String, String> properties) {

        final BeanWrapper src = new BeanWrapperImpl(source);
        final BeanWrapper trg = new BeanWrapperImpl(target);
        for (Entry<String, String> entry : properties.entrySet()) {
            trg.setPropertyValue(entry.getValue(), src.getPropertyValue(entry.getKey()));
        }
    }

    /**
     * 只複製屬性不為null
     * 
     * @param source
     *            來源
     * @param target
     *            目標
     */
    public static void copyBeanNotNullProperties(
        final Object source,
        final Object target) {
        try {
            NULL_AWARE_UTILS_BEAN.copyProperties(target, source);
        } catch (Exception e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
    }

    /**
     * 將properties的值更新到指定的bean
     * 
     * @param target
     * @param properties
     */
    public static void populate(
        final Object target,
        final Map<String, String> properties) {
        for (Entry<String, String> entry : properties.entrySet()) {
            try {

                Class<?> type = PropertyUtils.getPropertyType(target, entry.getKey());
                if (String.class.equals(type)) {
                    PropertyUtils.setProperty(target, entry.getKey(), entry.getValue());
                } else if (LocalDate.class.equals(type)) {
                    PropertyUtils.setProperty(
                        target,
                        entry.getKey(),
                        DateUtils.parseLocalDate(entry.getValue()));
                } else {
                    Method valueOf = MethodUtils
                        .getAccessibleMethod(type, "valueOf", String.class);
                    if (valueOf != null) {
                        Object value = valueOf.invoke(null, entry.getValue());
                        PropertyUtils.setProperty(target, entry.getKey(), value);
                    }

                }
            } catch (Exception e) {
                LOGGER.debug(e.getLocalizedMessage(), e);
            }
        }
    }

    /**
     * 將Map<String,String> 透過指定類別轉成 Map<String,Object>，假設key是指定類別的屬性
     * 
     * @param map
     * @param clazz
     * @return
     */
    public static <T> Map<String, Object> convertWithType(
        Map<String, String> map,
        Class<T> clazz) {
        Map<String, Object> newMap = new LinkedHashMap<>();
        if (null == map) {
            return newMap;
        }
        for (Entry<String, String> entry : map.entrySet()) {
            if (StringUtils.isEmpty(entry.getValue())) {
                continue;
            }
            try {
                String propertyName = entry.getKey();
                if (StringUtils.contains(propertyName, "-")) {
                    propertyName = StringUtils.substringAfter(propertyName, "-");
                }
                if (StringUtils.equals("class", propertyName)) {
                    newMap.put(entry.getKey(), entry.getValue());
                } else {
                    Class<?> type = findPropertyType(propertyName, clazz);
                    if (String.class.equals(type)) {
                        newMap.put(entry.getKey(), entry.getValue());
                    } else if (LocalDate.class.equals(type)) {
                        newMap.put(
                            entry.getKey(),
                            DateUtils.parseLocalDate(entry.getValue()));
                    } else {
                        Method valueOf = MethodUtils
                            .getAccessibleMethod(type, "valueOf", String.class);
                        if (valueOf != null) {
                            Object value = valueOf.invoke(null, entry.getValue());
                            newMap.put(entry.getKey(), value);
                        } else {
                            newMap.put(entry.getKey(), entry.getValue());
                        }
                    }
                }
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        return newMap;
    }

    /**
     * 找出指定屬性的型別
     * 
     * @param propertyName
     *            屬性名稱
     * @param clazz
     *            要找的類別
     * @return
     */
    public static Class<?> findPropertyType(String propertyName, Class<?> clazz) {
        Class<?> type;
        if (StringUtils.contains(propertyName, ".")) {
            String parentProperty = StringUtils.substringBefore(propertyName, ".");
            String childProperty = StringUtils.substringAfter(propertyName, ".");
            Class<?> parentClass = BeanUtils.findPropertyType(parentProperty, clazz);
            type = findPropertyType(childProperty, parentClass);
        } else {
            type = BeanUtils.findPropertyType(propertyName, clazz);
        }
        return type;
    }

    /**
     * 判斷物件的屬性是否為空值
     * 
     * @param bean
     *            要判斷的物件
     * @param name
     *            屬性名稱
     * @return
     */
    public static boolean isEmpty(Object bean, String name) {
        boolean result = true;
        Object value = null;
        try {
            value = PropertyUtils.getNestedProperty(bean, name);
        } catch (Exception e) {
            LOGGER.debug(e.getLocalizedMessage());
        }
        if (value != null) {
            if (value instanceof String) {
                result = StringUtils.isEmpty((String) value);
            } else {
                result = false;
            }
        }

        return result;
    }

    /**
     * 判斷兩個物件的指定屬性是否相同
     * 
     * @param bean1
     *            物件1
     * @param bean2
     *            物件2
     * @param propertyName
     *            屬性名稱
     * @return
     */
    public static boolean equals(Object bean1, Object bean2, String propertyName) {
        boolean result = false;
        try {
            Object value1 = PropertyUtils.getProperty(bean1, propertyName);
            Object value2 = PropertyUtils.getProperty(bean2, propertyName);
            if (value1 != null && value2 != null) {
                result = value1.equals(value2);
            } else if (value1 == null && value2 == null) {
                result = true;
            }
        } catch (Exception e) {
            LOGGER.debug(e.getLocalizedMessage(), e);
        }
        return result;
    }

    /**
     * 取得指定屬性的字串內容
     * 
     * @param bean
     *            指定物件
     * @param propertyName
     *            屬性名稱
     * @return
     */
    public static String getPropertyString(Object bean, String propertyName) {
        String value = "";
        try {
            Object object = PropertyUtils.getProperty(bean, propertyName);
            if (object != null) {
                value = object.toString();
            }
        } catch (Exception e) {
            LOGGER.debug(e.getLocalizedMessage(), e);
        }

        return value;
    }

    /**
     * 設定Bean的屬性
     * 
     * @param bean
     * @param name
     * @param value
     */
    public static void setProperty(Object bean, String name, Object value) {
        try {
            PropertyUtils.setProperty(bean, name, value);
        } catch (Exception e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
    }

    public static Object getProperty(Object bean, String name) {
        Object value = null;
        try {
            value = PropertyUtils.getNestedProperty(bean, name);
        } catch (Exception e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
        return value;
    }

    /**
     * 更新欄位是Entity型態的
     * 
     * @param source
     * @param service
     * @param fieldNames
     */
    public static <T, ID extends Serializable> void mergeEntityTypeFields(
        Object source,
        CrudService<T, String> service,
        String... fieldNames) {
        for (String fieldName : fieldNames) {
            if (!isEmpty(source, fieldName + ".id")) {
                String id = getPropertyString(source, fieldName + ".id");
                setProperty(source, fieldName, service.findOne(id));
            } else if (service instanceof CountryCodeService
                && !isEmpty(source, fieldName + ".code")) {
                String code = getPropertyString(source, fieldName + ".code");
                setProperty(source, fieldName, service.findOne("code", code));
            } else {
                setProperty(source, fieldName, null);
            }
        }
    }
}
