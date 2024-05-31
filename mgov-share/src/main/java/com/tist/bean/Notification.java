package com.tist.bean;

import java.util.HashMap;
import java.util.Map;

/**
 * 通知
 * 
 * @author Franky
 */
public class Notification {

    /** 主旨 */
    private String subject;

    /** 收件人 */
    private String toName;

    /** 收件人電子信箱 */
    private String toEmail;

    /** 樣板資料來源 */
    private Map<String, Object> model = new HashMap<>();

    /** 樣板路徑 */
    private String template;

    private Map<String, byte[]> attachs = new HashMap<>();

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getToName() {
        return toName;
    }

    public void setToName(String toName) {
        this.toName = toName;
    }

    public String getToEmail() {
        return toEmail;
    }

    public void setToEmail(String toEmail) {
        this.toEmail = toEmail;
    }

    public Map<String, Object> getModel() {
        return model;
    }

    public void setModel(Map<String, Object> model) {
        this.model = model;
    }

    public String getTemplate() {
        return template;
    }

    public void setTemplate(String template) {
        this.template = template;
    }

    public Map<String, byte[]> getAttachs() {
        return attachs;
    }

    public void setAttachs(Map<String, byte[]> attachs) {
        this.attachs = attachs;
    }

}
