package com.tist.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

/**
 * 身心障礙日間照顧及住宿式照顧費用補助 dcc由來是亂翻譯的Disability carer conservation
 * 
 * @author Franky
 */
@Entity
@Table(name = "app_dcc_")
@DiscriminatorValue("dcc")
@PrimaryKeyJoinColumn(name = "app_help_id_")
public class AppDcc extends AppHelp {

    private static final long serialVersionUID = 6893805083638739538L;

    public AppDcc() {
        setAppType(AppType.身心障礙日間照顧及住宿式照顧費用補助);
    }

    /**
     * 障礙類別
     * <ul>
     * <li>01：視覺障礙</li>
     * <li>02：聽覺機能障礙</li>
     * <li>03：聲音或語言機能障礙</li>
     * <li>04：肢體障礙</li>
     * <li>05：智能障礙</li>
     * <li>06：多重障礙</li>
     * <li>07：重要器官失去功能</li>
     * <li>08：顏面損傷</li>
     * <li>09：植物人</li>
     * <li>10：失智症</li>
     * <li>11：自閉症</li>
     * <li>12：染色體異常</li>
     * <li>13：先天代謝異常</li>
     * <li>14：其他先天缺陷</li>
     * <li>15：慢性精神病</li>
     * <li>16：平衡機能障礙</li>
     * <li>17：頑性（難治型）癲癇症</li>
     * <li>18：罕見疾病</li>
     * <li>99：多重障障別不明</li>
     * </ul>
     */
    private SysConfig cripType;

    /**
     * 障礙等級
     * <ul>
     * <li>1：輕度</li>
     * <li>2：中度</li>
     * <li>3：重度</li>
     * <li>4：極重度</li>
     * </ul>
     */
    private CripLevelType cripLevel;

    /** 鑑定日期 */
    private LocalDate identDate;

    /** 重新鑑定年月 */
    private String reidentYm;

    /** 居住狀況 */
    private LiveType liveType;

    /** 居住狀況開始日期 */
    private LocalDate liveDate;

    /** 居住狀況縣市 */
    private CountryCode liveCity;

    /** 居住狀況鄉鎮 */
    private CountryCode liveTown;

    /**
     * 補助資格
     * 
     * <ul>
     * <li>1:一般身份</li>
     * <li>2:年滿30歲以上</li>
     * <li>3:年滿20歲以上其父母一方滿65歲以上</li>
     * <li>4:家中有2名以上身心障礙者</li>
     * <li>5:65歲以上老人</li>
     * </ul>
     */
    private SysConfig helpType;

    /** 經濟狀況是否為低收 */
    private Boolean lowIncome;

    /**
     * 補助身分
     * <ul>
     * <li>1:一般</li>
     * <li>2:緊急安置</li>
     * <li>3:路倒遊民</li>
     * </ul>
     */
    private SysConfig helpStatus;

    /**
     * 托育養護性質
     * <ul>
     * <li>1:住宿養護</li>
     * <li>2:日間托育</li>
     * </ul>
     */
    private SysConfig helpNature;

    /**
     * 托育養護機構
     */
    private DaycareAgency daycareAgency;

    /** 入院日期 */
    private LocalDate inDate;

    /** 離院日期 */
    private LocalDate outDate;

    /** 聯絡人姓名 */
    private String contactName;

    /** 聯絡人電話 */
    private String contactTel;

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

    @Column(name = "live_type_id_", length = 10)
    public LiveType getLiveType() {
        return liveType;
    }

    public void setLiveType(LiveType liveType) {
        this.liveType = liveType;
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

    @NotNull
    @ManyToOne
    @JoinColumn(name = "help_type_id_")
    public SysConfig getHelpType() {
        return helpType;
    }

    public void setHelpType(SysConfig helpType) {
        this.helpType = helpType;
    }

    @Column(name = "low_income_")
    public Boolean getLowIncome() {
        return lowIncome;
    }

    public void setLowIncome(Boolean lowIncome) {
        this.lowIncome = lowIncome;
    }

    @NotNull
    @ManyToOne
    @JoinColumn(name = "help_status_id_")
    public SysConfig getHelpStatus() {
        return helpStatus;
    }

    public void setHelpStatus(SysConfig helpStatus) {
        this.helpStatus = helpStatus;
    }

    @NotNull
    @ManyToOne
    @JoinColumn(name = "help_nature_id_")
    public SysConfig getHelpNature() {
        return helpNature;
    }

    public void setHelpNature(SysConfig helpNature) {
        this.helpNature = helpNature;
    }

    @ManyToOne
    @JoinColumn(name = "daycare_agency_id_")
    public DaycareAgency getDaycareAgency() {
        return daycareAgency;
    }

    public void setDaycareAgency(DaycareAgency daycareAgency) {
        this.daycareAgency = daycareAgency;
    }

    @Column(name = "in_date_")
    public LocalDate getInDate() {
        return inDate;
    }

    public void setInDate(LocalDate inDate) {
        this.inDate = inDate;
    }

    @Column(name = "out_date_")
    public LocalDate getOutDate() {
        return outDate;
    }

    public void setOutDate(LocalDate outDate) {
        this.outDate = outDate;
    }

    @Column(name = "contact_name_")
    public String getContactName() {
        return contactName;
    }

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    @Column(name = "contact_tel_")
    public String getContactTel() {
        return contactTel;
    }

    public void setContactTel(String contactTel) {
        this.contactTel = contactTel;
    }

}
