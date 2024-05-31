package com.tist.bean.welfare;

import org.apache.commons.lang3.StringUtils;

import com.tist.util.BeanTool;

/**
 * 指定欄位順序
 * 
 * @author Franky
 *
 */
public interface FieldFixedOrder {

    /**
     * 取得所有欄位
     * 
     * @return
     */
    String[] getAllFields();

    public static <T extends FieldFixedOrder> T parse(String input, Class<T> clazz) {
        T bean = null;
        try {
            bean = clazz.newInstance();
            String fields[] = bean.getAllFields();
            if (StringUtils.endsWith(input, "@@")) {
                String[] tokens = input.split("\\|\\||@@");
                if (fields.length == tokens.length) {
                    for (int i = 0; i < tokens.length; i++) {
                        BeanTool.setProperty(bean, fields[i], tokens[i]);
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return bean;
    }
}
