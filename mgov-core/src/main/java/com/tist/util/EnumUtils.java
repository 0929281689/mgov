package com.tist.util;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 列舉工具
 * 
 * @author Franky
 */
public class EnumUtils {

    private EnumUtils() {

    }

    /**
     * 將指定代碼轉換成指定列舉的型態
     * 
     * @param enumClass
     *            列舉型態
     * @param code
     *            代碼
     * @return
     */
    public static <T extends Enum<T> & Encodable> T getValueOf(Class<T> enumClass,
        String code) {
        for (T e : enumClass.getEnumConstants()) {
            if (e.getCode().equals(code)) {
                return e;
            }
        }
        throw new IllegalArgumentException(
            "No enum const " + enumClass.getName() + " for code \'" + code + "\'");
    }

    /**
     * 將指定的列舉轉換成Map
     * 
     * @param enumClass
     * 
     * @return
     */
    public static <T extends Enum<T> & Encodable> Map<String, T> getMap(
        Class<T> enumClass) {
        Map<String, T> map = new LinkedHashMap<>();
        for (T e : enumClass.getEnumConstants()) {
            map.put(e.toString(), e);
        }
        return map;
    }
}
