package com.tist.config;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import com.tist.bean.sso.HeterogeneousSystem;

/**
 * 後台設定
 * 
 * @author Franky
 */
@Component
@ConfigurationProperties(prefix = "tist.admin")
public class TistAdminConfig {

    public static final String DEFAULT_LOGIN_SUCCESS_URL = "/admin/index";

    /**
     * 後台樣式設定
     */
    private String theme;

    /**
     * 上傳路徑
     */
    private String upload;

    /**
     * 系統名稱
     */
    private String systemName;

    /**
     * 寄件者信箱
     */
    private String mailFrom;

    /**
     * 單位層級上限
     */
    private int maxDepartLevel;

    /**
     * 登入成功後的網址
     */
    private String loginSuccessUrl;

    private List<HeterogeneousSystem> heterogeneousSystems;

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public String getUpload() {
        return upload;
    }

    public void setUpload(String upload) {
        this.upload = upload;
    }

    public int getMaxDepartLevel() {
        return maxDepartLevel;
    }

    public void setMaxDepartLevel(int maxDepartLevel) {
        this.maxDepartLevel = maxDepartLevel;
    }

    public List<HeterogeneousSystem> getHeterogeneousSystems() {
        if (null == heterogeneousSystems) {
            heterogeneousSystems = new ArrayList<>();
        }
        return heterogeneousSystems;
    }

    public void setHeterogeneousSystems(List<HeterogeneousSystem> heterogeneousSystems) {
        this.heterogeneousSystems = heterogeneousSystems;
    }

    public String getSystemName() {
        return systemName;
    }

    public void setSystemName(String systemName) {
        this.systemName = systemName;
    }

    public String getMailFrom() {
        return mailFrom;
    }

    public void setMailFrom(String mailFrom) {
        this.mailFrom = mailFrom;
    }

    public String getLoginSuccessUrl() {
        return (!StringUtils.isEmpty(loginSuccessUrl)) ? loginSuccessUrl
            : DEFAULT_LOGIN_SUCCESS_URL;
    }

    public void setLoginSuccessUrl(String loginSuccessUrl) {
        this.loginSuccessUrl = loginSuccessUrl;
    }

}
