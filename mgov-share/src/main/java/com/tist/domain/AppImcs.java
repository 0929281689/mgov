package com.tist.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

/**
 * 傷病醫療看護費補助
 * 
 * imcs由來是亂翻譯的Injuries Medical Care Subsidies
 * 
 * @author Franky
 */
@Entity
@Table(name = "app_imcs_")
@DiscriminatorValue("imcs")
@PrimaryKeyJoinColumn(name = "app_help_id_")
public class AppImcs extends AppHelp {

    private static final long serialVersionUID = 1034880224226016048L;

    public AppImcs() {
        setAppType(AppType.傷病醫療看護費補助);
    }

    /**
     * 申請項目
     * <ul>
     * <li>H:醫療</li>
     * <li>C:看護</li>
     * </ul>
     */
    private List<SysConfig> appItems;

    private List<String> appItemIds;

    /** 申請表專用 */
    private List<String> appItemBoxs;

    /**
     * 身份別
     * <ul>
     * <li>L:低收入戶</li>
     * <li>M:中低收入戶</li>
     * <li>Z:所得1.5倍(一般)</li>
     * </ul>
     */
    private SysConfig appIdl;

    /** 領有重大傷病卡 */
    private Boolean sickCard;

    /** 世居 */
    private Boolean lived;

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

    /**
     * 稱謂
     */
    private SysConfig position;

    @ManyToMany
    @JoinTable(
        name = "app_imcs_app_item_",
        joinColumns = { @JoinColumn(name = "app_imcs_id_") },
        inverseJoinColumns = { @JoinColumn(name = "app_item_id_") },
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "app_imcs_id_", "app_item_id_" }))
    public List<SysConfig> getAppItems() {
        if (null == appItems) {
            appItems = new ArrayList<>();
        }
        return appItems;
    }

    public void setAppItems(List<SysConfig> appItems) {
        this.appItems = appItems;
    }

    @Transient
    public List<String> getAppItemIds() {
        if (null == appItemIds) {
            appItemIds = getAppItems()
                .stream()
                .map(item -> item.getId())
                .collect(Collectors.toList());
        }
        return appItemIds;
    }

    public void setAppItemIds(List<String> appItemIds) {
        this.appItemIds = appItemIds;
    }

    @ManyToOne
    @JoinColumn(name = "app_idl_id_")
    public SysConfig getAppIdl() {
        return appIdl;
    }

    public void setAppIdl(SysConfig appIdl) {
        this.appIdl = appIdl;
    }

    @Column(name = "sick_card_")
    public Boolean getSickCard() {
        return sickCard;
    }

    public void setSickCard(Boolean sickCard) {
        this.sickCard = sickCard;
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

    @ManyToOne
    @JoinColumn(name = "position_id_")
    public SysConfig getPosition() {
        return position;
    }

    public void setPosition(SysConfig position) {
        this.position = position;
    }

}
