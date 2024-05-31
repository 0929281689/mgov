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
 * 中低老人特別照顧津貼 opsca由來是亂翻譯的Old People Special Care Allowance
 * 
 * @author Franky
 */
@Entity
@Table(name = "app_opsca_")
@DiscriminatorValue("opsca")
@PrimaryKeyJoinColumn(name = "app_help_id_")
public class AppOpsca extends AppHelp {

    private static final long serialVersionUID = 1905088768785337144L;

    public AppOpsca() {
        setAppType(AppType.中低收入老人特照津貼);
    }

    /** 申請人稱謂 */
    private SysConfig position;

    /**
     * 申請人與受照顧者關係
     * <ul>
     * <li>01:夫</li>
     * <li>02:妻</li>
     * <li>03:兒子</li>
     * <li>04:女兒</li>
     * <li>05:子媳</li>
     * <li>06:孫子</li>
     * <li>07:孫女</li>
     * <li>08:女婿</li>
     * <li>99:其他</li>
     * </ul>
     */
    private SysConfig careRel;

    /** 申請人與受照顧者關係其他說明 */
    private String careRelOther;

    /**
     * 受照顧者身份別
     * <ul>
     * <li>7:中老1.5倍以下</li>
     * <li>8:中老1.5倍~2.5倍</li>
     * <li>:無</li>
     * </ul>
     */
    private SysConfig appIdl;

    /** 受照顧者 */
    private AppHelpPerson carePerson;

    /** 受照顧者稱謂 */
    private SysConfig carePosition;

    /** 受照顧者障礙類別 */
    private SysConfig careCripType;

    /**
     * 障礙等級
     * <ul>
     * <li>1：輕度</li>
     * <li>2：中度</li>
     * <li>3：重度</li>
     * <li>4：極重度</li>
     * <li>5：未達列等標準</li>
     * </ul>
     */
    private CripLevelType careCripLevel;

    /** 違建 */
    private Boolean houseIllegal;

    /** 遷入日期 */
    private LocalDate liveDate;

    /** 遷入縣市 */
    private CountryCode liveCity;

    /** 遷入鄉鎮 */
    private CountryCode liveTown;

    /** 每月租金 */
    private Integer monthlyRent;

    /**
     * 建築種類
     * <ul>
     * <li>01:木</li>
     * <li>02:竹</li>
     * <li>03:土</li>
     * <li>04:磚</li>
     * <li>05:鋼筋水泥</li>
     * <li>99:其他</li>
     * </ul>
     */
    private SysConfig houseType;

    @ManyToOne
    @JoinColumn(name = "position_id_")
    public SysConfig getPosition() {
        return position;
    }

    public void setPosition(SysConfig position) {
        this.position = position;
    }

    @ManyToOne
    @JoinColumn(name = "care_rel_id_")
    public SysConfig getCareRel() {
        return careRel;
    }

    public void setCareRel(SysConfig careRel) {
        this.careRel = careRel;
    }

    @Column(name = "care_rel_other_")
    public String getCareRelOther() {
        return careRelOther;
    }

    public void setCareRelOther(String careRelOther) {
        this.careRelOther = careRelOther;
    }

    @ManyToOne
    @JoinColumn(name = "app_idl_id_")
    public SysConfig getAppIdl() {
        return appIdl;
    }

    public void setAppIdl(SysConfig appIdl) {
        this.appIdl = appIdl;
    }

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "care_person_id_")
    public AppHelpPerson getCarePerson() {
        return carePerson;
    }

    public void setCarePerson(AppHelpPerson carePerson) {
        this.carePerson = carePerson;
    }

    @ManyToOne
    @JoinColumn(name = "care_position_id_")
    public SysConfig getCarePosition() {
        return carePosition;
    }

    public void setCarePosition(SysConfig carePosition) {
        this.carePosition = carePosition;
    }

    @ManyToOne
    @JoinColumn(name = "care_crip_type_id_")
    public SysConfig getCareCripType() {
        return careCripType;
    }

    public void setCareCripType(SysConfig careCripType) {
        this.careCripType = careCripType;
    }

    @Column(name = "care_crip_level_", length = 10)
    public CripLevelType getCareCripLevel() {
        return careCripLevel;
    }

    public void setCareCripLevel(CripLevelType careCripLevel) {
        this.careCripLevel = careCripLevel;
    }

    @Column(name = "house_illegal_")
    public Boolean getHouseIllegal() {
        return houseIllegal;
    }

    public void setHouseIllegal(Boolean houseIllegal) {
        this.houseIllegal = houseIllegal;
    }

    @Column(name = "live_date_")
    public LocalDate getLiveDate() {
        return liveDate;
    }

    public void setLiveDate(LocalDate liveDate) {
        this.liveDate = liveDate;
    }

    @ManyToOne
    @JoinColumn(name = "live_city_id_")
    public CountryCode getLiveCity() {
        return liveCity;
    }

    public void setLiveCity(CountryCode liveCity) {
        this.liveCity = liveCity;
    }

    @ManyToOne
    @JoinColumn(name = "live_town_id_")
    public CountryCode getLiveTown() {
        return liveTown;
    }

    public void setLiveTown(CountryCode liveTown) {
        this.liveTown = liveTown;
    }

    @Column(name = "monthly_rent_")
    public Integer getMonthlyRent() {
        return monthlyRent;
    }

    public void setMonthlyRent(Integer monthlyRent) {
        this.monthlyRent = monthlyRent;
    }

    @ManyToOne
    @JoinColumn(name = "house_type_id_")
    public SysConfig getHouseType() {
        return houseType;
    }

    public void setHouseType(SysConfig houseType) {
        this.houseType = houseType;
    }

}