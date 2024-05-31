package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.validator.constraints.NotEmpty;

/**
 * 紀錄有安裝APP的行動裝置資訊
 * 
 * @author Franky
 */
@Entity
@Table(name = "mobile_device_")
public class MobileDevice extends AbstractEntity {

    private static final long serialVersionUID = 2598086983574054787L;

    /** 型號 */
    private String model;

    /** 作業系統類型 */
    private String platform;

    /** UUID */
    private String uuid;

    /** 作業系統版本號 */
    private String version;

    /** 裝置持有者 */
    private User owner;

    /** 在地行動版本 */
    private String appVersion;

    /** GCM 註冊的id */
    private String regId;

    @Column(name = "model_")
    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    @NotEmpty
    @Column(name = "platform_", nullable = false)
    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    @NotEmpty
    @Column(name = "uuid_", length = 32, nullable = false)
    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    @Column(name = "version_", length = 255)
    public String getVersion() {
        return version;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    @ManyToOne(optional = true)
    @JoinColumn(name = "owner_id_")
    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    @Column(name = "app_version_")
    public String getAppVersion() {
        return appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    @Column(name = "reg_id_")
    public String getRegId() {
        return regId;
    }

    public void setRegId(String regId) {
        this.regId = regId;
    }

}
