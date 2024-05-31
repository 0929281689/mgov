package com.tist.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.NotNull;

import org.apache.commons.lang3.StringUtils;

/**
 * 案件申請主檔
 * 
 * @author Franky
 */
@Entity
@Table(name = "app_help_")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(
    name = "help_type_",
    discriminatorType = DiscriminatorType.STRING,
    length = 10)
public abstract class AppHelp extends AbstractEntity {

    private static final long serialVersionUID = 3862662946435191904L;

    /** 申請人 */
    private AppHelpPerson appPerson;

    /** 案件類別 */
    private AppType appType;

    /** 申請案號 */
    private String appNo;

    /** 審查狀態 */
    private AppHelpStatus status;

    /** 申請年度 */
    private Integer appYear;

    /** 申請年度 */
    private LocalDate appDate;

    /** 證件備齊日 */
    private LocalDate docokDate;

    /** 金融機構 */
    private SysConfig payType;

    /** 受補助人身份證字號 */
    private String drawId;

    /** 受補助人姓名 */
    private String drawName;

    /** 局號 */
    private String drawBankno;

    /** 帳號 */
    private String drawAcctno;

    /** 戶號 */
    private String houseNo;

    /**
     * 居住情形
     * <ul>
     * <li>1:自有</li>
     * <li>2:配住</li>
     * <li>3:借住</li>
     * <li>4:租賃</li>
     * <li>9:其他</li>
     * </ul>
     */
    private SysConfig liveStatus;

    /** 案件所屬縣市 */
    private CountryCode caseCity;

    /** 案件所屬鄉鎮 */
    private CountryCode caseTown;

    /** 個資使用同意 */
    private Boolean agreePrivacyPolicy;

    /** 備註 */
    private String memo;

    /** 申請人陳述意見 */
    private String applicantMemo;

    /** 村(里)幹事調查意見 */
    private String villHeadMemo;

    /** 社工員訪查意見 */
    private String socialWorkersMemo;

    /** 收案人員 */
    private User firstOfficer;

    /** 初審人員 */
    private User middleOfficer;

    /** 複審人員 */
    private User topOfficer;

    /** 案件流程是否執行中 */
    private Boolean caseIsRun;

    /** 初審結案日期 */
    private LocalDate districtCloseDate;

    /** 簽體 */
    private String signedMessage;

    /** 憑證資料 */
    private String cert;

    /** 受補助人戶籍地址-縣市 */
    private CountryCode drawCity;

    /** 受補助人戶籍地址-鄉鎮區 */
    private CountryCode drawTown;

    /** 受補助人戶籍地址-村里 */
    private CountryCode drawVill;

    /** 受補助人戶籍地址-鄰 */
    private String drawLin;

    /** 受補助人戶籍地址-街路 */
    private String drawAddr;

    /** 拋轉到中央系統回傳的中央申辦案件編號 */
    private String centralGovCaseNo;

    /** 附件 */
    private List<FileAttach> attachs;

    /** 問卷調查 */
    private QuestionnaireFeedback feedback;

    /**
     * 是否可儲存並送件
     * 
     * @return
     */
    @Transient
    public boolean isAllowSendToTownshipOffice() {
        if (StringUtils.isEmpty(getId())) {
            return false;
        }
        return status == AppHelpStatus.申請;
    }

    /**
     * 是否可補件重送
     * 
     * @return
     */
    @Transient
    public boolean isAllowResendToTownshipOffice() {
        if (StringUtils.isEmpty(getId())) {
            return false;
        }
        return status == AppHelpStatus.公所退件;
    }

    /**
     * 是否可公所初審結案
     * 
     * @return
     */
    @Transient
    public boolean isAllowTownshipAgree() {
        if (StringUtils.isEmpty(getId())) {
            return false;
        }
        return status == AppHelpStatus.公所初審中 || status == AppHelpStatus.拋轉;
    }

    /**
     * 是否可公所初審退件
     * 
     * @return
     */
    @Transient
    public boolean isAllowTownshipReject() {
        if (StringUtils.isEmpty(getId())) {
            return false;
        }
        return status == AppHelpStatus.公所初審中;
    }

    @NotNull
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "app_person_id_", nullable = false)
    public AppHelpPerson getAppPerson() {
        return appPerson;
    }

    public void setAppPerson(AppHelpPerson appPerson) {
        this.appPerson = appPerson;
    }

    @Column(name = "app_type_", nullable = false, length = 30)
    public AppType getAppType() {
        return appType;
    }

    public void setAppType(AppType appType) {
        this.appType = appType;
    }

    /** 申請案號 */
    @Column(name = "app_no_", unique = true, nullable = false, length = 255)
    public String getAppNo() {
        return appNo;
    }

    public void setAppNo(String appNo) {
        this.appNo = appNo;
    }

    /** 審核狀態 */
    @Column(name = "status_", nullable = false)
    public AppHelpStatus getStatus() {
        return status;
    }

    public void setStatus(AppHelpStatus status) {
        this.status = status;
    }

    @Column(name = "app_year_")
    public Integer getAppYear() {
        return appYear;
    }

    public void setAppYear(Integer appYear) {
        this.appYear = appYear;
    }

    /** 申請日期 */
    @Column(name = "app_date_")
    public LocalDate getAppDate() {
        return appDate;
    }

    public void setAppDate(LocalDate appDate) {
        this.appDate = appDate;
    }

    /** 文件備齊日期 */
    @Column(name = "docok_date_")
    public LocalDate getDocokDate() {
        return docokDate;
    }

    public void setDocokDate(LocalDate docokDate) {
        this.docokDate = docokDate;
    }

    /** 金融機構 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "pay_type_id_")
    public SysConfig getPayType() {
        return payType;
    }

    public void setPayType(SysConfig payType) {
        this.payType = payType;
    }

    /** 受款人身份證字號 */
    @Column(name = "draw_id_", length = 10)
    public String getDrawId() {
        return drawId;
    }

    public void setDrawId(String drawId) {
        this.drawId = drawId;
    }

    /** 受款人姓名 */
    @Column(name = "draw_name_")
    public String getDrawName() {
        return drawName;
    }

    public void setDrawName(String drawName) {
        this.drawName = drawName;
    }

    /** 受款局號 */
    @Column(name = "draw_bankno_", length = 14)
    public String getDrawBankno() {
        return drawBankno;
    }

    public void setDrawBankno(String drawBankno) {
        this.drawBankno = drawBankno;
    }

    /** 受款帳號 */
    @Column(name = "draw_acctno_", length = 16)
    public String getDrawAcctno() {
        return drawAcctno;
    }

    public void setDrawAcctno(String drawAcctno) {
        this.drawAcctno = drawAcctno;
    }

    /** 戶號 */
    @Column(name = "house_no_", length = 255)
    public String getHouseNo() {
        return houseNo;
    }

    public void setHouseNo(String houseNo) {
        this.houseNo = houseNo;
    }

    /** 居住情形 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "live_status_id_")
    public SysConfig getLiveStatus() {
        return liveStatus;
    }

    public void setLiveStatus(SysConfig liveStatus) {
        this.liveStatus = liveStatus;
    }

    /** 案件所屬縣市代碼 */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "case_city_id_")
    public CountryCode getCaseCity() {
        return caseCity;
    }

    public void setCaseCity(CountryCode caseCity) {
        this.caseCity = caseCity;
    }

    /** 案件所屬鄉鎮代碼 */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "case_town_id_")
    public CountryCode getCaseTown() {
        return caseTown;
    }

    public void setCaseTown(CountryCode caseTown) {
        this.caseTown = caseTown;
    }

    /** 是否同意個資收集 */
    @Column(name = "agree_privacy_policy_")
    public Boolean getAgreePrivacyPolicy() {
        return agreePrivacyPolicy;
    }

    public void setAgreePrivacyPolicy(Boolean agreePrivacyPolicy) {
        this.agreePrivacyPolicy = agreePrivacyPolicy;
    }

    /** 備註 */
    @Column(name = "memo_", length = 4000)
    public String getMemo() {
        return memo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    /** 申請人陳述意見 */
    @Column(name = "applicant_memo_", length = 4000)
    public String getApplicantMemo() {
        return applicantMemo;
    }

    public void setApplicantMemo(String applicantMemo) {
        this.applicantMemo = applicantMemo;
    }

    /** 村(里)幹事調查意見 */
    @Column(name = "vill_head_memo_", length = 4000)
    public String getVillHeadMemo() {
        return villHeadMemo;
    }

    public void setVillHeadMemo(String villHeadMemo) {
        this.villHeadMemo = villHeadMemo;
    }

    /** 社工員訪查意見 */
    @Column(name = "social_workers_memo_", length = 4000)
    public String getSocialWorkersMemo() {
        return socialWorkersMemo;
    }

    public void setSocialWorkersMemo(String socialWorkersMemo) {
        this.socialWorkersMemo = socialWorkersMemo;
    }

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "first_officer_id_")
    public User getFirstOfficer() {
        return firstOfficer;
    }

    public void setFirstOfficer(User firstOfficer) {
        this.firstOfficer = firstOfficer;
    }

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "middle_officer_id_")
    public User getMiddleOfficer() {
        return middleOfficer;
    }

    public void setMiddleOfficer(User middleOfficer) {
        this.middleOfficer = middleOfficer;
    }

    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "top_officer_id_")
    public User getTopOfficer() {
        return topOfficer;
    }

    public void setTopOfficer(User topOfficer) {
        this.topOfficer = topOfficer;
    }

    @Column(name = "case_is_run_")
    public Boolean getCaseIsRun() {
        return caseIsRun;
    }

    public void setCaseIsRun(Boolean caseIsRun) {
        this.caseIsRun = caseIsRun;
    }

    @Column(name = "district_close_date_")
    public LocalDate getDistrictCloseDate() {
        return districtCloseDate;
    }

    public void setDistrictCloseDate(LocalDate districtCloseDate) {
        this.districtCloseDate = districtCloseDate;
    }

    @Column(name = "signed_message_", length = 4000)
    public String getSignedMessage() {
        return signedMessage;
    }

    public void setSignedMessage(String signedMessage) {
        this.signedMessage = signedMessage;
    }

    @Column(name = "cert_", length = 4000)
    public String getCert() {
        return cert;
    }

    public void setCert(String cert) {
        this.cert = cert;
    }

    /** 受補助人戶籍地址-縣市代碼 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "draw_city_id_")
    public CountryCode getDrawCity() {
        return drawCity;
    }

    public void setDrawCity(CountryCode drawCity) {
        this.drawCity = drawCity;
    }

    /** 受補助人戶籍地址-鄉鎮代碼 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "draw_town_id_")
    public CountryCode getDrawTown() {
        return drawTown;
    }

    public void setDrawTown(CountryCode drawTown) {
        this.drawTown = drawTown;
    }

    /** 受補助人戶籍地址-村里代碼 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "draw_vill_id_")
    public CountryCode getDrawVill() {
        return drawVill;
    }

    public void setDrawVill(CountryCode drawVill) {
        this.drawVill = drawVill;
    }

    /** 受補助人戶籍地址-鄰 */
    @Column(name = "draw_lin_", length = 60)
    public String getDrawLin() {
        return drawLin;
    }

    public void setDrawLin(String drawLin) {
        this.drawLin = drawLin;
    }

    /** 受補助人戶籍地址-街路巷弄名稱 */
    @Column(name = "draw_addr_")
    public String getDrawAddr() {
        return drawAddr;
    }

    public void setDrawAddr(String drawAddr) {
        this.drawAddr = drawAddr;
    }

    /** 中央政府系統的案件編號，有值代表已經有拋轉過資料給中央的系統 */
    @Column(name = "central_gov_case_no_")
    public String getCentralGovCaseNo() {
        return centralGovCaseNo;
    }

    public void setCentralGovCaseNo(String centralGovCaseNo) {
        this.centralGovCaseNo = centralGovCaseNo;
    }

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "app_help_attach_",
        joinColumns = { @JoinColumn(name = "app_help_id_") },
        inverseJoinColumns = { @JoinColumn(name = "attach_id_") },
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "app_help_id_", "attach_id_" }))
    public List<FileAttach> getAttachs() {
        if (null == attachs) {
            attachs = new ArrayList<>();
        }
        return attachs;
    }

    public void setAttachs(List<FileAttach> attachs) {
        this.attachs = attachs;
    }

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "feedback_id_")
    public QuestionnaireFeedback getFeedback() {
        return feedback;
    }

    public void setFeedback(QuestionnaireFeedback feedback) {
        this.feedback = feedback;
    }

}
