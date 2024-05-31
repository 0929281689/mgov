package com.tist.aop.interceptor;

import java.lang.reflect.Method;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.interceptor.AsyncUncaughtExceptionHandler;

/**
 * 非同步任務的例外處理
 * 
 * @author Franky
 */
public class CustomAsyncUncaughtExceptionHandler implements AsyncUncaughtExceptionHandler {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(CustomAsyncUncaughtExceptionHandler.class);

    @Override
    public void handleUncaughtException(Throwable throwable, Method method, Object... params) {
        StringBuilder sb = new StringBuilder();
        sb.append("Method: " + method.getName());
        sb.append(
            "Params: " + Stream.of(params).map(Object::toString).collect(Collectors.joining(",")));
        sb.append("Exception: " + throwable.getLocalizedMessage());
        LOGGER.warn(sb.toString());
    }
}
