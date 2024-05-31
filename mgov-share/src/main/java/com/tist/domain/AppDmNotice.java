package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.NotEmpty;

/**
 * 身障換證通知
 * 
 * @author Franky
 */
@Entity
@Table(
    name = "app_dm_notice_",
    uniqueConstraints = @UniqueConstraint(
        columnNames = { "city_id_", "frequency_", "id_no_" }))
public class AppDmNotice extends AbstractEntity {

    private static final long serialVersionUID = 3735254526712065633L;

    /** 縣市 */
    private CountryCode city;

    /** 鑑定次數 */
    private String frequency;

    /** 身分證字號 */
    private String idNo;

    /** 姓名 */
    private String cname;

    /** 障礙類別 */
    private SysConfig cripType;

    /** 障礙等級 */
    private CripLevelType cripLevel;

    /** 戶籍地址 */
    private String zapAddr;

    /** 通訊地址 */
    private String conAddr;

    /** 電話 */
    private String tel;

    /** 手機 */
    private String mobile;

    /** 指派的承辦人員 */
    private User assignUser;

    /** 是否已完成 */
    private Boolean completed;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "city_id_")
    public CountryCode getCity() {
        return city;
    }

    public void setCity(CountryCode city) {
        this.city = city;
    }

    @NotEmpty
    @Column(name = "frequency_", length = 10)
    public String getFrequency() {
        return frequency;
    }

    public void setFrequency(String frequency) {
        this.frequency = frequency;
    }

    @NotEmpty
    @Size(min = 10, max = 10)
    @Column(name = "id_no_", length = 10)
    public String getIdNo() {
        return idNo;
    }

    public void setIdNo(String idNo) {
        this.idNo = idNo;
    }

    @NotEmpty
    @Column(name = "cname_")
    public String getCname() {
        return cname;
    }

    public void setCname(String cname) {
        this.cname = cname;
    }

    @NotNull
    @ManyToOne
    @JoinColumn(name = "crip_type_id_")
    public SysConfig getCripType() {
        return cripType;
    }

    public void setCripType(SysConfig cripType) {
        this.cripType = cripType;
    }

    @NotNull
    @Column(name = "crip_level_", length = 10)
    public CripLevelType getCripLevel() {
        return cripLevel;
    }

    public void setCripLevel(CripLevelType cripLevel) {
        this.cripLevel = cripLevel;
    }

    @Column(name = "zap_addr_")
    public String getZapAddr() {
        return zapAddr;
    }

    public void setZapAddr(String zapAddr) {
        this.zapAddr = zapAddr;
    }

    @Column(name = "con_addr_")
    public String getConAddr() {
        return conAddr;
    }

    public void setConAddr(String conAddr) {
        this.conAddr = conAddr;
    }

    @Column(name = "tel_")
    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    @Column(name = "mobile_")
    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    @ManyToOne
    @JoinColumn(name = "assign_user_id_")
    public User getAssignUser() {
        return assignUser;
    }

    public void setAssignUser(User assignUser) {
        this.assignUser = assignUser;
    }

    @Column(name = "completed_")
    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }

}
