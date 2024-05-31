package com.tist.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;

/**
 * 低收入戶身障者租屋補助
 * 
 * ralipd由來是亂翻譯的Rental Assistance for Low-Income Persons with Disabilities
 * 
 * @author Franky
 */
@Entity
@Table(name = "app_ralipd_")
@DiscriminatorValue("ralipd")
@PrimaryKeyJoinColumn(name = "app_help_id_")
public class AppRalipd extends AppHelp {

    private static final long serialVersionUID = 2143000349231346390L;

    public AppRalipd() {
        setAppType(AppType.低收入戶身障者租屋補助);
    }

    /**
     * 項目別
     * <li>1:低收入戶</li>
     * <li>2:中低收入戶</li>
     * <li>3:一般</li>
     */
    private SysConfig item;

    /** 申請次數 */
    private Integer applyTimes;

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

    /** 租賃地址-縣市 */
    private CountryCode leaseCity;

    /** 租賃地址-鄉鎮 */
    private CountryCode leaseTown;

    /** 租賃地址-村里 */
    private CountryCode leaseVill;

    /** 租賃地址-鄰 */
    private String leaseLin;

    /** 租賃地址-街路 */
    private String leaseAddr;

    /** 居住狀況-世居 */
    private Boolean lived;

    /** 居住狀況-違建 */
    private Boolean houseIllegal;

    /** 租賃到期日 */
    private LocalDate leaseExpireDate;

    /** 租賃面積(坪/平方公尺) */
    private Float area;

    /** 每月租金 */
    private Integer monthlyRent;

    /** 每月領取其他補助金 */
    private Integer otherGrant;

    /** 申請人及其同住扶養者是否另有住宅 */
    private Boolean otherHouse;

    /** 代理人身份證字號 */
    private String deputyId;

    /** 代理人姓名 */
    private String deputyName;

    /**
     * 與代理人關係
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
    private SysConfig deputyRel;

    /** 代理人電話 */
    private String deputyTel;

    @ManyToOne
    @JoinColumn(name = "item_id_")
    public SysConfig getItem() {
        return item;
    }

    public void setItem(SysConfig item) {
        this.item = item;
    }

    @Column(name = "apply_times_")
    public Integer getApplyTimes() {
        return applyTimes;
    }

    public void setApplyTimes(Integer applyTimes) {
        this.applyTimes = applyTimes;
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

    @ManyToOne
    @JoinColumn(name = "lease_city_id_")
    public CountryCode getLeaseCity() {
        return leaseCity;
    }

    public void setLeaseCity(CountryCode leaseCity) {
        this.leaseCity = leaseCity;
    }

    @ManyToOne
    @JoinColumn(name = "lease_town_id_")
    public CountryCode getLeaseTown() {
        return leaseTown;
    }

    public void setLeaseTown(CountryCode leaseTown) {
        this.leaseTown = leaseTown;
    }

    @ManyToOne
    @JoinColumn(name = "lease_vill_id_")
    public CountryCode getLeaseVill() {
        return leaseVill;
    }

    public void setLeaseVill(CountryCode leaseVill) {
        this.leaseVill = leaseVill;
    }

    @Column(name = "lease_lin_", length = 10)
    public String getLeaseLin() {
        return leaseLin;
    }

    public void setLeaseLin(String leaseLin) {
        this.leaseLin = leaseLin;
    }

    @Column(name = "lease_addr_")
    public String getLeaseAddr() {
        return leaseAddr;
    }

    public void setLeaseAddr(String leaseAddr) {
        this.leaseAddr = leaseAddr;
    }

    @Column(name = "lived_")
    public Boolean getLived() {
        return lived;
    }

    public void setLived(Boolean lived) {
        this.lived = lived;
    }

    @Column(name = "house_illegal_")
    public Boolean getHouseIllegal() {
        return houseIllegal;
    }

    public void setHouseIllegal(Boolean houseIllegal) {
        this.houseIllegal = houseIllegal;
    }

    @Column(name = "lease_expire_date_")
    public LocalDate getLeaseExpireDate() {
        return leaseExpireDate;
    }

    public void setLeaseExpireDate(LocalDate leaseExpireDate) {
        this.leaseExpireDate = leaseExpireDate;
    }

    @Column(name = "area_")
    public Float getArea() {
        return area;
    }

    public void setArea(Float area) {
        this.area = area;
    }

    @Column(name = "monthly_rent_")
    public Integer getMonthlyRent() {
        return monthlyRent;
    }

    public void setMonthlyRent(Integer monthlyRent) {
        this.monthlyRent = monthlyRent;
    }

    @Column(name = "other_grant_")
    public Integer getOtherGrant() {
        return otherGrant;
    }

    public void setOtherGrant(Integer otherGrant) {
        this.otherGrant = otherGrant;
    }

    @Column(name = "other_house_")
    public Boolean getOtherHouse() {
        return otherHouse;
    }

    public void setOtherHouse(Boolean otherHouse) {
        this.otherHouse = otherHouse;
    }

    @Column(name = "deputy_id_")
    public String getDeputyId() {
        return deputyId;
    }

    public void setDeputyId(String deputyId) {
        this.deputyId = deputyId;
    }

    @Column(name = "deputy_name_")
    public String getDeputyName() {
        return deputyName;
    }

    public void setDeputyName(String deputyName) {
        this.deputyName = deputyName;
    }

    @ManyToOne
    @JoinColumn(name = "deputy_rel_id_")
    public SysConfig getDeputyRel() {
        return deputyRel;
    }

    public void setDeputyRel(SysConfig deputyRel) {
        this.deputyRel = deputyRel;
    }

    @Column(name = "deputy_tel_")
    public String getDeputyTel() {
        return deputyTel;
    }

    public void setDeputyTel(String deputyTel) {
        this.deputyTel = deputyTel;
    }

}
