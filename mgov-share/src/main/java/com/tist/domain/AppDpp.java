package com.tist.domain;

import java.time.LocalDate;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

/**
 * 身心障礙停車證 dpp由來是亂翻譯的Disability Parking Permit
 * 
 * @author Franky
 */
@Entity
@Table(name = "app_dpp_")
@DiscriminatorValue("dpp")
@PrimaryKeyJoinColumn(name = "app_help_id_")
public class AppDpp extends AppHelp {

    private static final long serialVersionUID = 4953896065093542569L;

    public AppDpp() {
        setAppType(AppType.身障停車證);
    }

    /** 身障者基本資料 */
    private AppHelpPerson cripPerson;

    /** 障礙類別 */
    private SysConfig cripType;

    /** 障礙等級 */
    private CripLevelType cripLevel;

    /** 鑑定日期 */
    private LocalDate identDate;

    /** 重新鑑定年月 */
    private String reidentYm;

    /** 有效期 */
    private LocalDate validDate;

    /** 是否取得ICF證明 */
    private Boolean obtainIcf;

    /** 手冊註銷及沒入日期 */
    private LocalDate stopDate;

    /** 手冊註銷及沒入原因 */
    private String stopCode;

    /** 有效期限 */
    private LocalDate expireDate;

    /** 停車證編號 */
    private String parkingPermitNo;

    /** 駕照號碼 */
    private String licenseNo;

    /** 牌照號碼 */
    private String carNo;

    /**
     * 牌照類型
     * <ul>
     * <li>0:汽車</li>
     * <li>1:機車</li>
     * </ul>
     */
    private SysConfig carType;

    /**
     * 與身障者關係
     * <ul>
     * <li>00:本人</li>
     * <li>01:父子</li>
     * <li>02:父女</li>
     * <li>03:母子</li>
     * <li>04:母女</li>
     * <li>05:兄弟姊妹</li>
     * <li>06:配偶</li>
     * <li>07:親戚</li>
     * <li>08:教養機構負責人</li>
     * <li>09:村里鄰長、社工員、里幹事</li>
     * <li>10:祖孫</li>
     * <li>11:祖孫女</li>
     * <li>99:其他</li>
     * </ul>
     */
    private SysConfig relation;

    /** 核發日期 */
    private LocalDate checkDate;

    /**
     * 申請方式
     * <ul>
     * <li>1:自辦</li>
     * <li>2:委託</li>
     * <li>3:郵寄</li>
     * <li>4:上網申請</li>
     * <li>5:稅務局申請</li>
     * <li>6:公所送件</li>
     * </ul>
     */
    private SysConfig appKind;

    /**
     * 舊證處理方式
     * <ul>
     * <li>1:繳回</li>
     * <li>2:未繳回</li>
     * <li>3:遺失切結書</li>
     * </ul>
     */
    private SysConfig dealKind;

    /** 發文日期 */
    private LocalDate govDate;

    /** 發文文號 */
    private String govDoc;

    /**
     * 領證方式
     * <ul>
     * <li>01:自領</li>
     * <li>02:回寄民眾</li>
     * </ul>
     */
    private SysConfig getWay;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "crip_person_id_")
    public AppHelpPerson getCripPerson() {
        return cripPerson;
    }

    public void setCripPerson(AppHelpPerson cripPerson) {
        this.cripPerson = cripPerson;
    }

    @ManyToOne
    @JoinColumn(name = "crip_type_id_")
    public SysConfig getCripType() {
        return cripType;
    }

    public void setCripType(SysConfig cripType) {
        this.cripType = cripType;
    }

    @Column(name = "crip_level_", length = 10)
    public CripLevelType getCripLevel() {
        return cripLevel;
    }

    public void setCripLevel(CripLevelType cripLevel) {
        this.cripLevel = cripLevel;
    }

    @Column(name = "ident_date_")
    public LocalDate getIdentDate() {
        return identDate;
    }

    public void setIdentDate(LocalDate identDate) {
        this.identDate = identDate;
    }

    @Column(name = "reident_ym_", length = 10)
    public String getReidentYm() {
        return reidentYm;
    }

    public void setReidentYm(String reidentYm) {
        this.reidentYm = reidentYm;
    }

    @Column(name = "valid_date_")
    public LocalDate getValidDate() {
        return validDate;
    }

    public void setValidDate(LocalDate validDate) {
        this.validDate = validDate;
    }

    @Column(name = "obtain_icf_")
    public Boolean getObtainIcf() {
        return obtainIcf;
    }

    public void setObtainIcf(Boolean obtainIcf) {
        this.obtainIcf = obtainIcf;
    }

    @Column(name = "local_date_")
    public LocalDate getStopDate() {
        return stopDate;
    }

    public void setStopDate(LocalDate stopDate) {
        this.stopDate = stopDate;
    }

    @Column(name = "stop_code_")
    public String getStopCode() {
        return stopCode;
    }

    public void setStopCode(String stopCode) {
        this.stopCode = stopCode;
    }

    @Column(name = "expire_date_")
    public LocalDate getExpireDate() {
        return expireDate;
    }

    public void setExpireDate(LocalDate expireDate) {
        this.expireDate = expireDate;
    }

    @Column(name = "parking_permit_no_")
    public String getParkingPermitNo() {
        return parkingPermitNo;
    }

    public void setParkingPermitNo(String parkingPermitNo) {
        this.parkingPermitNo = parkingPermitNo;
    }

    @Column(name = "license_no_")
    public String getLicenseNo() {
        return licenseNo;
    }

    public void setLicenseNo(String licenseNo) {
        this.licenseNo = licenseNo;
    }

    @Column(name = "car_no_")
    public String getCarNo() {
        return carNo;
    }

    public void setCarNo(String carNo) {
        this.carNo = carNo;
    }

    @ManyToOne
    @JoinColumn(name = "car_type_id_")
    public SysConfig getCarType() {
        return carType;
    }

    public void setCarType(SysConfig carType) {
        this.carType = carType;
    }

    @ManyToOne
    @JoinColumn(name = "relation_id_")
    public SysConfig getRelation() {
        return relation;
    }

    public void setRelation(SysConfig relation) {
        this.relation = relation;
    }

    @Column(name = "check_date_")
    public LocalDate getCheckDate() {
        return checkDate;
    }

    public void setCheckDate(LocalDate checkDate) {
        this.checkDate = checkDate;
    }

    @ManyToOne
    @JoinColumn(name = "app_kind_id_")
    public SysConfig getAppKind() {
        return appKind;
    }

    public void setAppKind(SysConfig appKind) {
        this.appKind = appKind;
    }

    @ManyToOne
    @JoinColumn(name = "deal_kind_id_")
    public SysConfig getDealKind() {
        return dealKind;
    }

    public void setDealKind(SysConfig dealKind) {
        this.dealKind = dealKind;
    }

    @Column(name = "gov_date_")
    public LocalDate getGovDate() {
        return govDate;
    }

    public void setGovDate(LocalDate govDate) {
        this.govDate = govDate;
    }

    @Column(name = "gov_doc_")
    public String getGovDoc() {
        return govDoc;
    }

    public void setGovDoc(String govDoc) {
        this.govDoc = govDoc;
    }

    @ManyToOne
    @JoinColumn(name = "get_way_")
    public SysConfig getGetWay() {
        return getWay;
    }

    public void setGetWay(SysConfig getWay) {
        this.getWay = getWay;
    }

}
