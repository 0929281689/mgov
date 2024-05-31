package com.tist.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 在地行動設定
 * 
 * @author Franky
 */
@Component
@ConfigurationProperties(prefix = "mgov")
public class MgovConfig {

    /** 預設縣市代碼 */
    private String cityCode;

    /** 村里幹事角色名稱 */
    private String villageOfficerRole;

    /** 公所承辦角色名稱 */
    private String townOfficerRole;

    /** OTP存活時間 */
    private int otpLifeHour;

    public String getCityCode() {
        return cityCode;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public String getVillageOfficerRole() {
        return villageOfficerRole;
    }

    public void setVillageOfficerRole(String villageOfficerRole) {
        this.villageOfficerRole = villageOfficerRole;
    }

    public String getTownOfficerRole() {
        return townOfficerRole;
    }

    public void setTownOfficerRole(String townOfficerRole) {
        this.townOfficerRole = townOfficerRole;
    }

    public int getOtpLifeHour() {
        return otpLifeHour;
    }

    public void setOtpLifeHour(int otpLifeHour) {
        this.otpLifeHour = otpLifeHour;
    }

}
