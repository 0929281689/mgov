package com.tist.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.MapKeyColumn;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

/**
 * 身心障礙手冊 dm由來是亂翻譯的Disability Manual
 * 
 * @author Franky
 */
@Entity
@Table(name = "app_dm_")
@DiscriminatorValue("dm")
@PrimaryKeyJoinColumn(name = "app_help_id_")
public class AppDm extends AppHelp {

    private static final long serialVersionUID = -1573042767596148455L;

    public AppDm() {
        setAppType(AppType.身心障礙證明換證);
    }

    /** 換證通知 */
    private AppDmNotice notice;

    /** 申請項目 */
    private DmAppKind appKind;

    /** 公文送達地址-縣市 */
    private CountryCode paperCity;

    /** 公文送達地址-鄉鎮 */
    private CountryCode paperTown;

    /** 公文送達地址-村里 */
    private CountryCode paperVill;

    /** 公文送達地址-鄰 */
    private String paperLin;

    /** 公文送達地址-街路名稱 */
    private String paperAddr;

    /** 公文送達地址備註 */
    private String paperMemo;

    /** 是否放棄健保減免 */
    private Boolean quitInsmid;

    /**
     * 職業狀況
     * <ul>
     * <li>01:農林漁牧</li>
     * <li>02:工礦</li>
     * <li>03:商</li>
     * <li>04:軍公教</li>
     * <li>05:個人服務業</li>
     * <li>06:自由業</li>
     * <li>97:無（在學）</li>
     * <li>98:無（不在學）</li>
     * <li>99:其他</li>
     * </ul>
     */
    private SysConfig jobKind;

    /**
     * 經濟狀況
     * <ul>
     * <li>4：一般戶</li>
     * <li>2：中低收入戶</li>
     * <li>1：低收入戶</li>
     * </ul>
     */
    private SysConfig familyEconstat;

    /**
     * 照顧負荷狀況
     */
    private Map<DmCareStatusType, Integer> careStatusNumbers;

    /** 監護人姓名 */
    private String contCname;

    /** 監護人生日 */
    private LocalDate contBirthday;

    /**
     * 與監護人的關係
     * <ul>
     * <li>1：父子/女</li>
     * <li>2：母子/女</li>
     * <li>3：兄弟姐妹</li>
     * <li>4：配偶</li>
     * <li>5：親戚</li>
     * <li>6：安置機構人員</li>
     * <li>9：其他</li>
     * </ul>
     */
    private SysConfig contRel;

    /** 與監護人的關係選擇親戚時的稱謂 */
    private String contTitle;

    /** 與監護人的關係選擇其他時的說明 */
    private String contRelOther;

    /** 監護人性別 */
    private Gender contGender;

    /** 監護人聯絡電話 */
    private String contTel;

    /** 監護人聯絡手機 */
    private String contMobile;

    /** 監護人聯絡地址 */
    private String contAddr;

    /** 主要照顧者姓名 */
    private String careCname;

    /** 主要照顧者生日 */
    private LocalDate careBirthday;

    /**
     * 與主要照顧者的關係
     * <ul>
     * <li>1：父子/女</li>
     * <li>2：母子/女</li>
     * <li>3：兄弟姐妹</li>
     * <li>4：配偶</li>
     * <li>5：親戚</li>
     * <li>9：其他</li>
     * </ul>
     */
    private SysConfig careRel;

    /** 與主要照顧者的關係選擇親戚時的稱謂 */
    private String careTitle;

    /** 與主要照顧者的關係選擇其他時的說明 */
    private String careRelOther;

    /** 主要照顧者性別 */
    private Gender careGender;

    /** 主要照顧者聯絡電話 */
    private String careTel;

    /** 主要照顧者聯絡手機 */
    private String careMobile;

    /** 主要照顧者聯絡地址 */
    private String careAddr;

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

    /** 初次鑑定日期 */
    private LocalDate initialDate;

    /** 原鑑定醫院 */
    private String lastHosp;

    /**
     * 需求評估場所
     * <ul>
     * <li>1：住居所</li>
     * <li>2：安置機構</li>
     * <li>3：工作場所</li>
     * <li>9：其他</li>
     * </ul>
     */
    private SysConfig asseSite;

    /**
     * 溝通方式
     * <ul>
     * <li>1：口語（聽說均可）</li>
     * <li>2：筆寫</li>
     * <li>3：溝通輔具</li>
     * <li>5：口譯</li>
     * <li>6：手譯</li>
     * <li>4：其他</li>
     * </ul>
     */
    private SysConfig commMode;

    /**
     * 溝通方式選擇口語的語言
     * <ul>
     * <li>1：國語</li>
     * <li>2：閩南語</li>
     * <li>3：客家話</li>
     * <li>4：原住民語</li>
     * <li>5：其他</li>
     * </ul>
     */
    private SysConfig language;

    /** 溝通方式選擇其他的說明 */
    private String cmodeOther;

    /**
     * 致殘原因
     * <ul>
     * <li>01：先天</li>
     * <li>02：疾病</li>
     * <li>03：意外</li>
     * <li>04：交通事故</li>
     * <li>05：職業傷害</li>
     * <li>06：戰爭</li>
     * <li>99：其他</li>
     * </ul>
     */
    private SysConfig cripReason;

    /** 致殘年度 */
    private Integer cripYear;

    /** 是否有福利服務申請項目 */
    private Boolean requireWelfareSerivce;

    /**
     * 無申請需求的說明選項
     * <ul>
     * <li>1:需要社會工作人員主動聯繫</li>
     * <li>2:不需要社會工作人員主動聯繫</li>
     * </ul>
     */
    private SysConfig noNeed;

    /**
     * 主要法定福利服務項目
     * <ul>
     * <li>01:身心障礙者專用停車位識別證</li>
     * <li>05:搭乘國內大眾運輸工具必要陪伴者優惠</li>
     * <li>06:身心障礙者個人照顧服務進入公、民營風景區、康樂場所或文教設施必要陪伴者優惠</li>
     * <li>02:身心障礙者個人照顧服務</li>
     * <li>03:身心障礙者家庭照顧者服務</li>
     * <li>04:身心障礙者經濟補助</li>
     * </ul>
     */
    private List<SysConfig> mainWelfareServices;

    private List<String> mainWelfareServiceIds;

    /**
     * 細項法定福利服務項目
     * <p>
     * 身心障礙者個人照顧服務
     * </p>
     * <ul>
     * <li>01:居家護理</li>
     * <li>02:居家復健</li>
     * <li>03:身體照顧及家務服務</li>
     * <li>04:送餐服務</li>
     * <li>29:友善服務</li>
     * <li>06:生活重建</li>
     * <li>07:心理重建</li>
     * <li>08:社區居住</li>
     * <li>09:婚姻及生育輔導</li>
     * <li>17:家庭托顧</li>
     * <li>10:日間照顧服務</li>
     * <li>30:社區日間作業設施服務</li>
     * <li>11:全日型住宿式照顧</li>
     * <li>31:夜間住宿式照顧</li>
     * <li>12:課後照顧</li>
     * <li>13:自立生活支持服務</li>
     * <li>14:行為輔導</li>
     * <li>32:情緒支持</li>
     * <li>33:復康巴士</li>
     * <li>05:輔具服務</li>
     * </ul>
     * 
     * <p>
     * 身心障礙者家庭照顧者服務
     * </p>
     * <ul>
     * <li>15:臨時及短期照顧</li>
     * <li>16:照顧者支持</li>
     * <li>18:照顧者訓練及研習</li>
     * <li>34:家庭關懷訪視及服務</li>
     * </ul>
     * 
     * <p>
     * 身心障礙者經濟補助
     * </p>
     * <ul>
     * <li>19:生活補助費</li>
     * <li>20:日間照顧費用補助</li>
     * <li>21:住宿式照顧費用補助</li>
     * <li>22:醫療費用補助</li>
     * <li>23:居家照顧費用補助</li>
     * <li>24:輔具費用補助</li>
     * <li>25:房屋租金補助</li>
     * <li>26:購屋貸款利息補貼</li>
     * <li>27:購買停車位貸款利息補貼</li>
     * <li>28:承租停車位補助</li>
     * </ul>
     */
    private List<SysConfig> subWelfareServices;

    private List<String> subWelfareServiceIds;

    /** 居住狀況，與其他系統的liveStatus衝突只好另外開一個 */
    private SysConfig liveSituation;

    @ManyToOne
    @JoinColumn(name = "notice_id_", referencedColumnName = "id_")
    public AppDmNotice getNotice() {
        return notice;
    }

    public void setNotice(AppDmNotice notice) {
        this.notice = notice;
    }

    @Column(name = "app_kind_", length = 10)
    public DmAppKind getAppKind() {
        return appKind;
    }

    public void setAppKind(DmAppKind appKind) {
        this.appKind = appKind;
    }

    @ManyToOne
    @JoinColumn(name = "paper_city_id_")
    public CountryCode getPaperCity() {
        return paperCity;
    }

    public void setPaperCity(CountryCode paperCity) {
        this.paperCity = paperCity;
    }

    @ManyToOne
    @JoinColumn(name = "paper_town_id_")
    public CountryCode getPaperTown() {
        return paperTown;
    }

    public void setPaperTown(CountryCode paperTown) {
        this.paperTown = paperTown;
    }

    @ManyToOne
    @JoinColumn(name = "paper_vill_id_")
    public CountryCode getPaperVill() {
        return paperVill;
    }

    public void setPaperVill(CountryCode paperVill) {
        this.paperVill = paperVill;
    }

    @Column(name = "paper_lin_")
    public String getPaperLin() {
        return paperLin;
    }

    public void setPaperLin(String paperLin) {
        this.paperLin = paperLin;
    }

    @Column(name = "paper_addr_")
    public String getPaperAddr() {
        return paperAddr;
    }

    public void setPaperAddr(String paperAddr) {
        this.paperAddr = paperAddr;
    }

    @Column(name = "paper_memo_")
    public String getPaperMemo() {
        return paperMemo;
    }

    public void setPaperMemo(String paperMemo) {
        this.paperMemo = paperMemo;
    }

    @Column(name = "quit_insmid_")
    public Boolean getQuitInsmid() {
        return quitInsmid;
    }

    public void setQuitInsmid(Boolean quitInsmid) {
        this.quitInsmid = quitInsmid;
    }

    @ManyToOne
    @JoinColumn(name = "job_kind_id_")
    public SysConfig getJobKind() {
        return jobKind;
    }

    public void setJobKind(SysConfig jobKind) {
        this.jobKind = jobKind;
    }

    @ManyToOne
    @JoinColumn(name = "family_econstat_id_")
    public SysConfig getFamilyEconstat() {
        return familyEconstat;
    }

    public void setFamilyEconstat(SysConfig familyEconstat) {
        this.familyEconstat = familyEconstat;
    }

    @ElementCollection
    @CollectionTable(
        name = "app_dm_care_status_number_",
        joinColumns = @JoinColumn(name = "app_dm_id_"),
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "app_dm_id_", "case_status_type_" }))
    @MapKeyColumn(name = "case_status_type_")
    @Column(name = "number_")
    public Map<DmCareStatusType, Integer> getCareStatusNumbers() {
        if (null == careStatusNumbers) {
            careStatusNumbers = new HashMap<>();
        }
        return careStatusNumbers;
    }

    public void setCareStatusNumbers(Map<DmCareStatusType, Integer> careStatusNumbers) {
        this.careStatusNumbers = careStatusNumbers;
    }

    @Column(name = "cont_cname_")
    public String getContCname() {
        return contCname;
    }

    public void setContCname(String contCname) {
        this.contCname = contCname;
    }

    @Column(name = "cont_birthday_")
    public LocalDate getContBirthday() {
        return contBirthday;
    }

    public void setContBirthday(LocalDate contBirthday) {
        this.contBirthday = contBirthday;
    }

    @ManyToOne
    @JoinColumn(name = "cont_rel_id_")
    public SysConfig getContRel() {
        return contRel;
    }

    public void setContRel(SysConfig contRel) {
        this.contRel = contRel;
    }

    @Column(name = "cont_title_")
    public String getContTitle() {
        return contTitle;
    }

    public void setContTitle(String contTitle) {
        this.contTitle = contTitle;
    }

    @Column(name = "cont_rel_other_")
    public String getContRelOther() {
        return contRelOther;
    }

    public void setContRelOther(String contRelOther) {
        this.contRelOther = contRelOther;
    }

    @Column(name = "cont_gender_", length = 10)
    public Gender getContGender() {
        return contGender;
    }

    public void setContGender(Gender contGender) {
        this.contGender = contGender;
    }

    @Column(name = "cont_tel_")
    public String getContTel() {
        return contTel;
    }

    public void setContTel(String contTel) {
        this.contTel = contTel;
    }

    @Column(name = "cont_mobile_")
    public String getContMobile() {
        return contMobile;
    }

    public void setContMobile(String contMobile) {
        this.contMobile = contMobile;
    }

    @Column(name = "cont_addr_")
    public String getContAddr() {
        return contAddr;
    }

    public void setContAddr(String contAddr) {
        this.contAddr = contAddr;
    }

    @Column(name = "care_cname_")
    public String getCareCname() {
        return careCname;
    }

    public void setCareCname(String careCname) {
        this.careCname = careCname;
    }

    @Column(name = "care_birthday_")
    public LocalDate getCareBirthday() {
        return careBirthday;
    }

    public void setCareBirthday(LocalDate careBirthday) {
        this.careBirthday = careBirthday;
    }

    @ManyToOne
    @JoinColumn(name = "care_rel_id_")
    public SysConfig getCareRel() {
        return careRel;
    }

    public void setCareRel(SysConfig careRel) {
        this.careRel = careRel;
    }

    @Column(name = "care_title_")
    public String getCareTitle() {
        return careTitle;
    }

    public void setCareTitle(String careTitle) {
        this.careTitle = careTitle;
    }

    @Column(name = "care_rel_other_")
    public String getCareRelOther() {
        return careRelOther;
    }

    public void setCareRelOther(String careRelOther) {
        this.careRelOther = careRelOther;
    }

    @Column(name = "care_gender_", length = 10)
    public Gender getCareGender() {
        return careGender;
    }

    public void setCareGender(Gender careGender) {
        this.careGender = careGender;
    }

    @Column(name = "care_tel_")
    public String getCareTel() {
        return careTel;
    }

    public void setCareTel(String careTel) {
        this.careTel = careTel;
    }

    @Column(name = "care_mobile_")
    public String getCareMobile() {
        return careMobile;
    }

    public void setCareMobile(String careMobile) {
        this.careMobile = careMobile;
    }

    @Column(name = "care_addr_")
    public String getCareAddr() {
        return careAddr;
    }

    public void setCareAddr(String careAddr) {
        this.careAddr = careAddr;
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

    @Column(name = "initial_date_")
    public LocalDate getInitialDate() {
        return initialDate;
    }

    public void setInitialDate(LocalDate initialDate) {
        this.initialDate = initialDate;
    }

    @Column(name = "last_hosp_")
    public String getLastHosp() {
        return lastHosp;
    }

    public void setLastHosp(String lastHosp) {
        this.lastHosp = lastHosp;
    }

    @ManyToOne
    @JoinColumn(name = "asse_site_id_")
    public SysConfig getAsseSite() {
        return asseSite;
    }

    public void setAsseSite(SysConfig asseSite) {
        this.asseSite = asseSite;
    }

    @ManyToOne
    @JoinColumn(name = "comm_mode_id_")
    public SysConfig getCommMode() {
        return commMode;
    }

    public void setCommMode(SysConfig commMode) {
        this.commMode = commMode;
    }

    @ManyToOne
    @JoinColumn(name = "language_id_")
    public SysConfig getLanguage() {
        return language;
    }

    public void setLanguage(SysConfig language) {
        this.language = language;
    }

    @Column(name = "cmode_other_")
    public String getCmodeOther() {
        return cmodeOther;
    }

    public void setCmodeOther(String cmodeOther) {
        this.cmodeOther = cmodeOther;
    }

    @ManyToOne
    @JoinColumn(name = "crip_reason_id_")
    public SysConfig getCripReason() {
        return cripReason;
    }

    public void setCripReason(SysConfig cripReason) {
        this.cripReason = cripReason;
    }

    @Column(name = "crip_year_")
    public Integer getCripYear() {
        return cripYear;
    }

    public void setCripYear(Integer cripYear) {
        this.cripYear = cripYear;
    }

    @Column(name = "require_welfare_serivce_")
    public Boolean getRequireWelfareSerivce() {
        return requireWelfareSerivce;
    }

    public void setRequireWelfareSerivce(Boolean requireWelfareSerivce) {
        this.requireWelfareSerivce = requireWelfareSerivce;
    }

    @ManyToOne
    @JoinColumn(name = "no_need_id_")
    public SysConfig getNoNeed() {
        return noNeed;
    }

    public void setNoNeed(SysConfig noNeed) {
        this.noNeed = noNeed;
    }

    @ManyToMany
    @JoinTable(
        name = "app_dm_main_welfare_service_",
        joinColumns = { @JoinColumn(name = "app_dm_id_") },
        inverseJoinColumns = { @JoinColumn(name = "main_welfare_service_id_") },
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "app_dm_id_", "main_welfare_service_id_" }))
    public List<SysConfig> getMainWelfareServices() {
        if (null == mainWelfareServices) {
            mainWelfareServices = new ArrayList<>();
        }
        return mainWelfareServices;
    }

    public void setMainWelfareServices(List<SysConfig> mainWelfareServices) {
        this.mainWelfareServices = mainWelfareServices;
    }

    @Transient
    public List<String> getMainWelfareServiceIds() {
        if (null == mainWelfareServiceIds) {
            mainWelfareServiceIds = getMainWelfareServices()
                .stream()
                .map(SysConfig::getId)
                .collect(Collectors.toList());
        }
        return mainWelfareServiceIds;
    }

    public void setMainWelfareServiceIds(List<String> mainWelfareServiceIds) {
        this.mainWelfareServiceIds = mainWelfareServiceIds;
    }

    @ManyToMany
    @JoinTable(
        name = "app_dm_sub_welfare_service_",
        joinColumns = { @JoinColumn(name = "app_dm_id_") },
        inverseJoinColumns = { @JoinColumn(name = "sub_welfare_service_id_") },
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "app_dm_id_", "sub_welfare_service_id_" }))
    public List<SysConfig> getSubWelfareServices() {
        if (null == subWelfareServices) {
            subWelfareServices = new ArrayList<>();
        }
        return subWelfareServices;
    }

    public void setSubWelfareServices(List<SysConfig> subWelfareServices) {
        this.subWelfareServices = subWelfareServices;
    }

    @Transient
    public List<String> getSubWelfareServiceIds() {
        if (null == subWelfareServiceIds) {
            subWelfareServiceIds = getSubWelfareServices()
                .stream()
                .map(SysConfig::getId)
                .collect(Collectors.toList());
        }
        return subWelfareServiceIds;
    }

    public void setSubWelfareServiceIds(List<String> subWelfareServiceIds) {
        this.subWelfareServiceIds = subWelfareServiceIds;
    }

    @ManyToOne
    @JoinColumn(name = "live_situation_id_")
    public SysConfig getLiveSituation() {
        return liveSituation;
    }

    public void setLiveSituation(SysConfig liveSituation) {
        this.liveSituation = liveSituation;
    }

}
