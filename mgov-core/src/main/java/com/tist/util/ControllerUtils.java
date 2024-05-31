package com.tist.util;

import com.google.common.base.CaseFormat;

/**
 * Spring MVC Controller工具
 * 
 * @author Franky
 */
public class ControllerUtils {

    /**
     * 取得Controller對應的Lower Hyphen 名稱
     * 
     * @param clazz
     * @return
     */
    public static String getLowerHyphen(Class<?> clazz) {
        return CaseFormat.UPPER_CAMEL.to(
            CaseFormat.LOWER_HYPHEN,
            clazz.getSimpleName().replaceAll("Controller", ""));
    }

    /**
     * 取得Controller對應的Upper Underscore名稱
     * 
     * @param clazz
     * @return
     */
    public static String getUpperUnderscore(Class<?> clazz) {
        return CaseFormat.UPPER_CAMEL.to(
            CaseFormat.UPPER_UNDERSCORE,
            clazz.getSimpleName().replaceAll("Controller", ""));
    }

    /**
     * 取得Controller對應的index名稱
     * 
     * @param clazz
     * @return
     */
    public static String getAdminViewIndex(Class<?> clazz) {
        String base = getLowerHyphen(clazz);
        return String.format("/admin/%s/%s-index", base, base);
    }

    /**
     * 取得Controller對應的input名稱
     * 
     * @param clazz
     * @return
     */
    public static String getAdminViewInput(Class<?> clazz) {
        String base = getLowerHyphen(clazz);
        return String.format("/admin/%s/%s-input", base, base);
    }
}
