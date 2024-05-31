package com.tist.domain;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.apache.commons.lang3.StringUtils;
import org.apache.commons.lang3.builder.ToStringBuilder;

/**
 * 案件申請相關人員資料
 * 
 * @author Franky
 */
@Entity
@Table(name = "app_help_person_")
public class AppHelpPerson extends AbstractEntity {

    /**
     * 
     */
    private static final long serialVersionUID = -8199754214899264808L;

    private SysConfig nateCode;
    private String personId;
    private String name;
    private Gender gender;
    private LocalDate birthday;
    private SysConfig marry;

    private CountryCode zapCity;
    private CountryCode zapTown;
    private CountryCode zapVill;
    private String zapLin;
    private String zapAddr;

    private CountryCode conCity;
    private CountryCode conTown;
    private CountryCode conVill;
    private String conLin;
    private String conAddr;

    private String tel1;
    private String tel2;
    private String mobile1;
    private String mobile2;
    private String email;
    private Boolean aborigine;
    /**
     * 教育程度
     * <ul>
     * <li>1：不識字</li>
     * <li>2：小學</li>
     * <li>3：國中</li>
     * <li>4：高中（職）</li>
     * <li>5：專科</li>
     * <li>6：大學</li>
     * <li>7：碩士(含以上)</li>
     * <li>8：幼兒園</li>
     * </ul>
     */
    private SysConfig eduLevel;

    @Override
    public int hashCode() {
        return getPersonId().hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (!(obj instanceof AppHelpPerson)) {
            return false;
        }

        return getPersonId().equals(((AppHelpPerson) obj).getPersonId());
    }

    /** 國籍 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "nate_code_id_")
    public SysConfig getNateCode() {
        return nateCode;
    }

    public void setNateCode(SysConfig nateCode) {
        this.nateCode = nateCode;
    }

    /** 身份證字號 */
    @Column(name = "person_id_", nullable = false, length = 10, unique = true)
    public String getPersonId() {
        return personId;
    }

    public void setPersonId(String personId) {
        if (!StringUtils.isEmpty(personId)) {
            personId = personId.toUpperCase();
            if (personId.length() > 1) {
                char chr = personId.charAt(1);
                if (chr == '1') {
                    setGender(Gender.男);
                } else {
                    setGender(Gender.女);
                }
            }
        }
        this.personId = personId;
    }

    /** 申請人姓名 */
    @Column(name = "name_", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    /** 申請人性別 */
    @Column(name = "gender_")
    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    /** 生日 */
    @Column(name = "birthday_")
    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    /** 婚姻 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "marry_id_")
    public SysConfig getMarry() {
        return marry;
    }

    public void setMarry(SysConfig marry) {
        this.marry = marry;
    }

    /** 戶籍地址-縣市 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "zap_city_id_")
    public CountryCode getZapCity() {
        return zapCity;
    }

    public void setZapCity(CountryCode zapCity) {
        this.zapCity = zapCity;
    }

    /** 戶籍地址-鄉鎮代碼 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "zap_town_id_")
    public CountryCode getZapTown() {
        return zapTown;
    }

    public void setZapTown(CountryCode zapTown) {
        this.zapTown = zapTown;
    }

    /** 戶籍地址-村里代碼 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "zap_vill_id_")
    public CountryCode getZapVill() {
        return zapVill;
    }

    public void setZapVill(CountryCode zapVill) {
        this.zapVill = zapVill;
    }

    /** 戶籍地址-鄰 */
    @Column(name = "zap_lin_", length = 60)
    public String getZapLin() {
        return zapLin;
    }

    public void setZapLin(String zapLin) {
        this.zapLin = zapLin;
    }

    /** 戶籍地址-街路巷弄名稱 */
    @Column(name = "zap_addr_", length = 255)
    public String getZapAddr() {
        return zapAddr;
    }

    public void setZapAddr(String zapAddr) {
        this.zapAddr = zapAddr;
    }

    /** 通訊地址-縣市代碼 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "con_city_id_")
    public CountryCode getConCity() {
        return conCity;
    }

    public void setConCity(CountryCode conCity) {
        this.conCity = conCity;
    }

    /** 通訊地址-鄉鎮代碼 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "con_town_id_")
    public CountryCode getConTown() {
        return conTown;
    }

    public void setConTown(CountryCode conTown) {
        this.conTown = conTown;
    }

    /** 通訊地址-村里代碼 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "con_vill_id_")
    public CountryCode getConVill() {
        return conVill;
    }

    public void setConVill(CountryCode conVill) {
        this.conVill = conVill;
    }

    /** 通訊地址-鄰 */
    @Column(name = "con_lin_", length = 60)
    public String getConLin() {
        return conLin;
    }

    public void setConLin(String conLin) {
        this.conLin = conLin;
    }

    /** 通訊地址-街路巷弄名稱 */
    @Column(name = "con_addr_", length = 255)
    public String getConAddr() {
        return conAddr;
    }

    public void setConAddr(String conAddr) {
        this.conAddr = conAddr;
    }

    /** 聯絡電話1 */
    @Column(name = "tel1_", length = 255)
    public String getTel1() {
        return tel1;
    }

    public void setTel1(String tel1) {
        this.tel1 = tel1;
    }

    /** 聯絡電話2 */
    @Column(name = "tel2_", length = 255)
    public String getTel2() {
        return tel2;
    }

    public void setTel2(String tel2) {
        this.tel2 = tel2;
    }

    /** 行動電話1 */
    @Column(name = "mobile1_", length = 255)
    public String getMobile1() {
        return mobile1;
    }

    public void setMobile1(String mobile1) {
        this.mobile1 = mobile1;
    }

    /** 行動電話2 */
    @Column(name = "mobile2_", length = 255)
    public String getMobile2() {
        return mobile2;
    }

    public void setMobile2(String mobile2) {
        this.mobile2 = mobile2;
    }

    @Column(name = "email_", length = 255)
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /** 是否為原住民 */
    @Column(name = "aborigine_")
    public Boolean getAborigine() {
        return aborigine;
    }

    public void setAborigine(Boolean aborigine) {
        this.aborigine = aborigine;
    }

    @ManyToOne
    @JoinColumn(name = "edu_level_id_")
    public SysConfig getEduLevel() {
        return eduLevel;
    }

    public void setEduLevel(SysConfig eduLevel) {
        this.eduLevel = eduLevel;
    }

    @Transient
    public long getAge() {
        long age = 0;
        if (birthday != null) {
            age = ChronoUnit.YEARS.between(birthday, LocalDate.now());
        }
        return age;
    }

    @Override
    public String toString() {
        return ToStringBuilder.reflectionToString(this);
    }

}
