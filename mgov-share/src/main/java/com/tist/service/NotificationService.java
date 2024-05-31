package com.tist.service;

import org.springframework.scheduling.annotation.Async;

import com.tist.bean.Notification;

/**
 * 通知服務
 * 
 * @author Franky
 */
public interface NotificationService {

    @Async
    void sendMail(Notification notification);
}
