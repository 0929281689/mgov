package com.tist.domain;

import java.time.LocalDate;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

/**
 * 已領福利
 * 
 * @author Franky
 */
@Entity
@Table(name = "welfare_record_")
public class WelfareRecord extends AbstractEntity {

    private static final long serialVersionUID = 686633912713238682L;

    /** 申請人 */
    private AppHelpPerson appPerson;

    /** 申請案號 */
    private String appNo;

    /** 申請日期 */
    private LocalDate appDate;

    /** 身份別 */
    private List<SysConfig> idents;

    /** 職業別 */
    private SysConfig jobCode;

    /** 職業別其他說明 */
    private String jobDesc;

    /** 申請項目 */
    private SysConfig socType;

    /** 款類別／補助比例 */
    private SysConfig lowType;

    /** 障礙類別 */
    private SysConfig cripType;

    /** 障礙等級 */
    private CripLevelType cripLevel;

    /** 入住機構 */
    private String orgName;

    /** 補助起值 */
    private String startYm;

    /** 補助迄值 */
    private String untilYm;

    /** 補助金額 */
    private String grantMny;

    /** 註銷/停發日期 */
    private LocalDate stopDate;

    /** 首月補助金額 */
    private Long appamt;

    /** 正常月補助金額 */
    private Long monappamt;

    /** 末月補助金額 */
    private Long lstappamt;

    /** 停發月補助金額 */
    private Long stopamt;

    @ManyToOne
    @JoinColumn(name = "app_person_id_")
    public AppHelpPerson getAppPerson() {
        return appPerson;
    }

    public void setAppPerson(AppHelpPerson appPerson) {
        this.appPerson = appPerson;
    }

    @Column(name = "app_no_", unique = true)
    public String getAppNo() {
        return appNo;
    }

    public void setAppNo(String appNo) {
        this.appNo = appNo;
    }

    @Column(name = "app_date_")
    public LocalDate getAppDate() {
        return appDate;
    }

    public void setAppDate(LocalDate appDate) {
        this.appDate = appDate;
    }

    @ManyToMany
    @JoinTable(
        name = "welfare_record_ident_",
        joinColumns = @JoinColumn(name = "welfare_record_id_"),
        inverseJoinColumns = @JoinColumn(name = "ident_id_"),
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "welfare_record_id_", "ident_id_" }))
    public List<SysConfig> getIdents() {
        return idents;
    }

    public void setIdents(List<SysConfig> idents) {
        this.idents = idents;
    }

    @ManyToOne
    @JoinColumn(name = "job_code_id_")
    public SysConfig getJobCode() {
        return jobCode;
    }

    public void setJobCode(SysConfig jobCode) {
        this.jobCode = jobCode;
    }

    @Column(name = "job_desc_")
    public String getJobDesc() {
        return jobDesc;
    }

    public void setJobDesc(String jobDesc) {
        this.jobDesc = jobDesc;
    }

    @ManyToOne
    @JoinColumn(name = "soc_type_id_")
    public SysConfig getSocType() {
        return socType;
    }

    public void setSocType(SysConfig socType) {
        this.socType = socType;
    }

    @ManyToOne
    @JoinColumn(name = "low_type_id_")
    public SysConfig getLowType() {
        return lowType;
    }

    public void setLowType(SysConfig lowType) {
        this.lowType = lowType;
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

    @Column(name = "org_name_")
    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    @Column(name = "start_ym_")
    public String getStartYm() {
        return startYm;
    }

    public void setStartYm(String startYm) {
        this.startYm = startYm;
    }

    @Column(name = "until_ym_")
    public String getUntilYm() {
        return untilYm;
    }

    public void setUntilYm(String untilYm) {
        this.untilYm = untilYm;
    }

    @Column(name = "grant_mny_")
    public String getGrantMny() {
        return grantMny;
    }

    public void setGrantMny(String grantMny) {
        this.grantMny = grantMny;
    }

    @Column(name = "stop_date_")
    public LocalDate getStopDate() {
        return stopDate;
    }

    public void setStopDate(LocalDate stopDate) {
        this.stopDate = stopDate;
    }

    @Column(name = "appamt")
    public Long getAppamt() {
        return appamt;
    }

    public void setAppamt(Long appamt) {
        this.appamt = appamt;
    }

    @Column(name = "monappamt")
    public Long getMonappamt() {
        return monappamt;
    }

    public void setMonappamt(Long monappamt) {
        this.monappamt = monappamt;
    }

    @Column(name = "lstappamt")
    public Long getLstappamt() {
        return lstappamt;
    }

    public void setLstappamt(Long lstappamt) {
        this.lstappamt = lstappamt;
    }

    @Column(name = "stopamt")
    public Long getStopamt() {
        return stopamt;
    }

    public void setStopamt(Long stopamt) {
        this.stopamt = stopamt;
    }

}
