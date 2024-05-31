package com.tist.service.impl;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

import javax.annotation.Resource;
import javax.mail.internet.InternetAddress;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.google.common.collect.Lists;
import com.tist.bean.Notification;
import com.tist.config.TistAdminConfig;
import com.tist.service.NotificationService;

import it.ozimov.springboot.templating.mail.model.impl.EmailAttachmentImpl;
import it.ozimov.springboot.templating.mail.model.impl.EmailImpl;
import it.ozimov.springboot.templating.mail.model.impl.EmailImpl.EmailImplBuilder;
import it.ozimov.springboot.templating.mail.service.EmailService;

@Service("com.tist.service.impl.NotificationServiceImpl")
public class NotificationServiceImpl implements NotificationService {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(NotificationServiceImpl.class);

    @Resource
    private TistAdminConfig config;

    @Resource
    private EmailService emailService;

    @Override
    public void sendMail(Notification notification) {
        try {

            EmailImplBuilder builder = EmailImpl
                .builder()
                .from(new InternetAddress(config.getMailFrom(), config.getSystemName()))
                .to(
                    Lists.newArrayList(
                        new InternetAddress(notification.getToEmail(),
                            notification.getToName())))
                .subject(notification.getSubject())
                .body("")
                .encoding(Charset.forName("UTF-8"));
            if (!notification.getAttachs().isEmpty()) {
                List<EmailAttachmentImpl> attachs = new ArrayList<>();
                for (Entry<String, byte[]> entry : notification.getAttachs().entrySet()) {
                    attachs.add(
                        EmailAttachmentImpl
                            .builder()
                            .attachmentName(entry.getKey())
                            .attachmentData(entry.getValue())
                            .build());
                }
                builder.attachments(attachs);
            }
            EmailImpl email = builder.build();

            notification.getModel().put("config", config);
            emailService.send(email, notification.getTemplate(), notification.getModel());
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error(e.getLocalizedMessage());
        }
    }

}
