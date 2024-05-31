package com.tist.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * GCM設定
 * 
 * @author Franky
 */
@Component
@ConfigurationProperties(prefix = "gcm")
public class GcmConfig {

    /** 是否啟用推播 */
    private boolean enable;

    /** API Key */
    private String apiKey;

    public boolean isEnable() {
        return enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

}
