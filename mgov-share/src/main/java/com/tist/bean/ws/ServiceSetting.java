package com.tist.bean.ws;

/**
 * Web Service設定
 * 
 * @author Franky
 */
public class ServiceSetting {

    /** SOAP Address */
    private String address;

    /** 帳號 */
    private String userId;

    /** 密碼 */
    private String password;

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}
