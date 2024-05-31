package com.tist.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * 民眾預約申請檔
 * 
 * @author Franky
 */
@Entity
@Table(name = "reservation_")
public class Reservation extends AbstractEntity {

    private static final long serialVersionUID = -2507275424872520608L;

    /** 預約編號 */
    private String no;

    /** 預約申辦類型 */
    private SysConfig appType;

    /** 狀態 */
    private ReservationStatusType status;

    /** 預約日期 */
    private LocalDate appDate;

    /** 姓名 */
    private String appUserName;

    /** 身份證字號 */
    private String appUserId;

    /** 是否為原住民 */
    private Boolean aboriginal;

    /** 電話 */
    private String tel;

    /** 戶籍地址-縣市 */
    private CountryCode zapCity;

    /** 戶籍地址-鄉鎮 */
    private CountryCode zapTown;

    /** 戶籍地址-村里 */
    private CountryCode zapVillage;

    /** 戶籍地址-鄰 */
    private String zapLin;

    /** 戶籍地址-街路 */
    private String zapRoad;

    /** 通訊地址-縣市 */
    private CountryCode conCity;

    /** 通訊地址-鄉鎮 */
    private CountryCode conTown;

    /** 通訊地址-村里 */
    private CountryCode conVillage;

    /** 通訊地址-鄰 */
    private String conLin;

    /** 通訊地址-街路 */
    private String conRoad;

    /** 承辦人 */
    private User underTaker;

    /** 結案日期 */
    private LocalDate closeDate;

    public Reservation() {
        status = ReservationStatusType.提出申請;
    }

    @Column(name = "no_", nullable = false, unique = true, length = 10)
    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    @ManyToOne
    @JoinColumn(name = "app_type_id_")
    public SysConfig getAppType() {
        return appType;
    }

    public void setAppType(SysConfig appType) {
        this.appType = appType;
    }

    @Column(name = "status_", length = 1)
    public ReservationStatusType getStatus() {
        return status;
    }

    public void setStatus(ReservationStatusType status) {
        this.status = status;
    }

    @Column(name = "app_date_")
    public LocalDate getAppDate() {
        return appDate;
    }

    public void setAppDate(LocalDate appDate) {
        this.appDate = appDate;
    }

    @Column(name = "app_user_name_")
    public String getAppUserName() {
        return appUserName;
    }

    public void setAppUserName(String appUserName) {
        this.appUserName = appUserName;
    }

    @Column(name = "app_user_id_")
    public String getAppUserId() {
        return appUserId;
    }

    public void setAppUserId(String appUserId) {
        this.appUserId = appUserId;
    }

    @Column(name = "aboriginal_")
    public Boolean getAboriginal() {
        return aboriginal;
    }

    public void setAboriginal(Boolean aboriginal) {
        this.aboriginal = aboriginal;
    }

    @Column(name = "tel_")
    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    @ManyToOne
    @JoinColumn(name = "zap_city_id_")
    public CountryCode getZapCity() {
        return zapCity;
    }

    public void setZapCity(CountryCode zapCity) {
        this.zapCity = zapCity;
    }

    @ManyToOne
    @JoinColumn(name = "zap_town_id_")
    public CountryCode getZapTown() {
        return zapTown;
    }

    public void setZapTown(CountryCode zapTown) {
        this.zapTown = zapTown;
    }

    @ManyToOne
    @JoinColumn(name = "zap_village_id_")
    public CountryCode getZapVillage() {
        return zapVillage;
    }

    public void setZapVillage(CountryCode zapVillage) {
        this.zapVillage = zapVillage;
    }

    @Column(name = "zap_lin_")
    public String getZapLin() {
        return zapLin;
    }

    public void setZapLin(String zapLin) {
        this.zapLin = zapLin;
    }

    @Column(name = "zap_road_")
    public String getZapRoad() {
        return zapRoad;
    }

    public void setZapRoad(String zapRoad) {
        this.zapRoad = zapRoad;
    }

    @ManyToOne
    @JoinColumn(name = "con_city_id_")
    public CountryCode getConCity() {
        return conCity;
    }

    public void setConCity(CountryCode conCity) {
        this.conCity = conCity;
    }

    @ManyToOne
    @JoinColumn(name = "con_town_id_")
    public CountryCode getConTown() {
        return conTown;
    }

    public void setConTown(CountryCode conTown) {
        this.conTown = conTown;
    }

    @ManyToOne
    @JoinColumn(name = "con_village_id_")
    public CountryCode getConVillage() {
        return conVillage;
    }

    public void setConVillage(CountryCode conVillage) {
        this.conVillage = conVillage;
    }

    @Column(name = "con_lin_")
    public String getConLin() {
        return conLin;
    }

    public void setConLin(String conLin) {
        this.conLin = conLin;
    }

    @Column(name = "con_road_")
    public String getConRoad() {
        return conRoad;
    }

    public void setConRoad(String conRoad) {
        this.conRoad = conRoad;
    }

    @ManyToOne
    @JoinColumn(name = "under_taker_id_")
    public User getUnderTaker() {
        return underTaker;
    }

    public void setUnderTaker(User underTaker) {
        this.underTaker = underTaker;
    }

    @Column(name = "close_date_")
    public LocalDate getCloseDate() {
        return closeDate;
    }

    public void setCloseDate(LocalDate closeDate) {
        this.closeDate = closeDate;
    }

}
