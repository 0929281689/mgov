package com.tist.service;

import org.springframework.scheduling.annotation.Async;

import com.tist.bean.gcm.Content;

/**
 * 整合GCM
 * 
 * @author Franky
 */
public interface GcmService {

    @Async
    void send(Content content);
}
