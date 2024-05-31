package com.tist.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import com.tist.bean.sftp.Config;

/**
 * 已領福利同步設定
 * 
 * @author Franky
 */
@Component
@ConfigurationProperties(prefix = "tist.welfare")
public class SyncWelfareConfig {

    /** 同步 設定 */
    private List<Config> configs;

    public List<Config> getConfigs() {
        if (null == configs) {
            configs = new ArrayList<>();
        }
        return configs;
    }

    public void setConfigs(List<Config> configs) {
        this.configs = configs;
    }

}
