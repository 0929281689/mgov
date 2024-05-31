package com.tist.annotation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/**
 * 自動注入有實作Encodable 的Enum對應的數值
 * 
 * @author Franky
 */
@Documented
@Retention(RUNTIME)
@Target(FIELD)
public @interface EncodableResource {
    Class<?> value();
}
