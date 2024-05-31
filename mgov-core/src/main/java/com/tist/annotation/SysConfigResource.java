package com.tist.annotation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * 自動注入主代碼對應的子代碼
 * 
 * @author Franky
 */
@Documented
@Retention(RUNTIME)
@Target(FIELD)
public @interface SysConfigResource {

    /** 主代碼編號 */
    String value();
}
