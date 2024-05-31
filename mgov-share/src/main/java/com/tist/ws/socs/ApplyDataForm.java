
package com.tist.ws.socs;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>applyDataForm complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="applyDataForm"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://swis.mohw.gov.tw/socs/}formBean"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="aborigine" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="agree_yn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="app_date" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="app_year" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="apply_times" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="asst_mny" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="before_yn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="birthday" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="cname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="con_addr" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="con_city" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="con_lin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="con_town" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="con_vill" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="con_zip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="contact_name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="contact_tel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="crip_level" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="crip_type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="doc_code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="doc_other" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="docok_date" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="draw_acctno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="draw_bankno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="draw_id" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="draw_name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="from_cityno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="from_townno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="help_nature" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="help_status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="help_type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="helped" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="house_no" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="id_code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="id_name" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="id_no" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="id_rel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="id_tel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ident_date" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="in_date" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="item" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="job_code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="job_desc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="lease_area" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="lease_edate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="lease_mny" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="leease_addr" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="leease_city" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="leease_lin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="leease_town" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="leease_vill" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="leease_zip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="live_cityno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="live_date" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="live_memo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="live_status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="live_townno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="lived" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="low_income" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="marry" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="memo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="mobile1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="mobile2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="movein_date" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="nation" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="nojob_code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="nojob_desc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="org_code" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="other_house" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="position" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="reident_ym" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="remark" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="sex" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="soc_type" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="stand_year" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="tel1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="tel2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="tel_yn" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="work_ablt" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="zap_addr" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="zap_city" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="zap_lin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="zap_town" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="zap_vill" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="zap_zip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "applyDataForm", propOrder = {
    "aborigine",
    "agreeYn",
    "appDate",
    "appYear",
    "applyTimes",
    "asstMny",
    "beforeYn",
    "birthday",
    "cname",
    "conAddr",
    "conCity",
    "conLin",
    "conTown",
    "conVill",
    "conZip",
    "contactName",
    "contactTel",
    "cripLevel",
    "cripType",
    "docCode",
    "docOther",
    "docokDate",
    "drawAcctno",
    "drawBankno",
    "drawId",
    "drawName",
    "fromCityno",
    "fromTownno",
    "helpNature",
    "helpStatus",
    "helpType",
    "helped",
    "houseNo",
    "idCode",
    "idName",
    "idNo",
    "idRel",
    "idTel",
    "identDate",
    "inDate",
    "item",
    "jobCode",
    "jobDesc",
    "leaseArea",
    "leaseEdate",
    "leaseMny",
    "leeaseAddr",
    "leeaseCity",
    "leeaseLin",
    "leeaseTown",
    "leeaseVill",
    "leeaseZip",
    "liveCityno",
    "liveDate",
    "liveMemo",
    "liveStatus",
    "liveTownno",
    "lived",
    "lowIncome",
    "marry",
    "memo",
    "mobile1",
    "mobile2",
    "moveinDate",
    "nation",
    "nojobCode",
    "nojobDesc",
    "orgCode",
    "otherHouse",
    "position",
    "reidentYm",
    "remark",
    "sex",
    "socType",
    "standYear",
    "tel1",
    "tel2",
    "telYn",
    "workAblt",
    "zapAddr",
    "zapCity",
    "zapLin",
    "zapTown",
    "zapVill",
    "zapZip"
})
public class ApplyDataForm
    extends FormBean
{

    protected String aborigine;
    @XmlElement(name = "agree_yn")
    protected String agreeYn;
    @XmlElement(name = "app_date")
    protected String appDate;
    @XmlElement(name = "app_year")
    protected String appYear;
    @XmlElement(name = "apply_times")
    protected String applyTimes;
    @XmlElement(name = "asst_mny")
    protected String asstMny;
    @XmlElement(name = "before_yn")
    protected String beforeYn;
    protected String birthday;
    protected String cname;
    @XmlElement(name = "con_addr")
    protected String conAddr;
    @XmlElement(name = "con_city")
    protected String conCity;
    @XmlElement(name = "con_lin")
    protected String conLin;
    @XmlElement(name = "con_town")
    protected String conTown;
    @XmlElement(name = "con_vill")
    protected String conVill;
    @XmlElement(name = "con_zip")
    protected String conZip;
    @XmlElement(name = "contact_name")
    protected String contactName;
    @XmlElement(name = "contact_tel")
    protected String contactTel;
    @XmlElement(name = "crip_level")
    protected String cripLevel;
    @XmlElement(name = "crip_type")
    protected String cripType;
    @XmlElement(name = "doc_code")
    protected String docCode;
    @XmlElement(name = "doc_other")
    protected String docOther;
    @XmlElement(name = "docok_date")
    protected String docokDate;
    @XmlElement(name = "draw_acctno")
    protected String drawAcctno;
    @XmlElement(name = "draw_bankno")
    protected String drawBankno;
    @XmlElement(name = "draw_id")
    protected String drawId;
    @XmlElement(name = "draw_name")
    protected String drawName;
    @XmlElement(name = "from_cityno")
    protected String fromCityno;
    @XmlElement(name = "from_townno")
    protected String fromTownno;
    @XmlElement(name = "help_nature")
    protected String helpNature;
    @XmlElement(name = "help_status")
    protected String helpStatus;
    @XmlElement(name = "help_type")
    protected String helpType;
    protected String helped;
    @XmlElement(name = "house_no")
    protected String houseNo;
    @XmlElement(name = "id_code")
    protected String idCode;
    @XmlElement(name = "id_name")
    protected String idName;
    @XmlElement(name = "id_no")
    protected String idNo;
    @XmlElement(name = "id_rel")
    protected String idRel;
    @XmlElement(name = "id_tel")
    protected String idTel;
    @XmlElement(name = "ident_date")
    protected String identDate;
    @XmlElement(name = "in_date")
    protected String inDate;
    protected String item;
    @XmlElement(name = "job_code")
    protected String jobCode;
    @XmlElement(name = "job_desc")
    protected String jobDesc;
    @XmlElement(name = "lease_area")
    protected String leaseArea;
    @XmlElement(name = "lease_edate")
    protected String leaseEdate;
    @XmlElement(name = "lease_mny")
    protected String leaseMny;
    @XmlElement(name = "leease_addr")
    protected String leeaseAddr;
    @XmlElement(name = "leease_city")
    protected String leeaseCity;
    @XmlElement(name = "leease_lin")
    protected String leeaseLin;
    @XmlElement(name = "leease_town")
    protected String leeaseTown;
    @XmlElement(name = "leease_vill")
    protected String leeaseVill;
    @XmlElement(name = "leease_zip")
    protected String leeaseZip;
    @XmlElement(name = "live_cityno")
    protected String liveCityno;
    @XmlElement(name = "live_date")
    protected String liveDate;
    @XmlElement(name = "live_memo")
    protected String liveMemo;
    @XmlElement(name = "live_status")
    protected String liveStatus;
    @XmlElement(name = "live_townno")
    protected String liveTownno;
    protected String lived;
    @XmlElement(name = "low_income")
    protected String lowIncome;
    protected String marry;
    protected String memo;
    protected String mobile1;
    protected String mobile2;
    @XmlElement(name = "movein_date")
    protected String moveinDate;
    protected String nation;
    @XmlElement(name = "nojob_code")
    protected String nojobCode;
    @XmlElement(name = "nojob_desc")
    protected String nojobDesc;
    @XmlElement(name = "org_code")
    protected String orgCode;
    @XmlElement(name = "other_house")
    protected String otherHouse;
    protected String position;
    @XmlElement(name = "reident_ym")
    protected String reidentYm;
    protected String remark;
    protected String sex;
    @XmlElement(name = "soc_type")
    protected String socType;
    @XmlElement(name = "stand_year")
    protected String standYear;
    protected String tel1;
    protected String tel2;
    @XmlElement(name = "tel_yn")
    protected String telYn;
    @XmlElement(name = "work_ablt")
    protected String workAblt;
    @XmlElement(name = "zap_addr")
    protected String zapAddr;
    @XmlElement(name = "zap_city")
    protected String zapCity;
    @XmlElement(name = "zap_lin")
    protected String zapLin;
    @XmlElement(name = "zap_town")
    protected String zapTown;
    @XmlElement(name = "zap_vill")
    protected String zapVill;
    @XmlElement(name = "zap_zip")
    protected String zapZip;

    /**
     * 取得 aborigine 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAborigine() {
        return aborigine;
    }

    /**
     * 設定 aborigine 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAborigine(String value) {
        this.aborigine = value;
    }

    /**
     * 取得 agreeYn 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgreeYn() {
        return agreeYn;
    }

    /**
     * 設定 agreeYn 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgreeYn(String value) {
        this.agreeYn = value;
    }

    /**
     * 取得 appDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAppDate() {
        return appDate;
    }

    /**
     * 設定 appDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAppDate(String value) {
        this.appDate = value;
    }

    /**
     * 取得 appYear 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAppYear() {
        return appYear;
    }

    /**
     * 設定 appYear 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAppYear(String value) {
        this.appYear = value;
    }

    /**
     * 取得 applyTimes 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getApplyTimes() {
        return applyTimes;
    }

    /**
     * 設定 applyTimes 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setApplyTimes(String value) {
        this.applyTimes = value;
    }

    /**
     * 取得 asstMny 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAsstMny() {
        return asstMny;
    }

    /**
     * 設定 asstMny 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAsstMny(String value) {
        this.asstMny = value;
    }

    /**
     * 取得 beforeYn 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBeforeYn() {
        return beforeYn;
    }

    /**
     * 設定 beforeYn 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBeforeYn(String value) {
        this.beforeYn = value;
    }

    /**
     * 取得 birthday 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getBirthday() {
        return birthday;
    }

    /**
     * 設定 birthday 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setBirthday(String value) {
        this.birthday = value;
    }

    /**
     * 取得 cname 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCname() {
        return cname;
    }

    /**
     * 設定 cname 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCname(String value) {
        this.cname = value;
    }

    /**
     * 取得 conAddr 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConAddr() {
        return conAddr;
    }

    /**
     * 設定 conAddr 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConAddr(String value) {
        this.conAddr = value;
    }

    /**
     * 取得 conCity 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConCity() {
        return conCity;
    }

    /**
     * 設定 conCity 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConCity(String value) {
        this.conCity = value;
    }

    /**
     * 取得 conLin 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConLin() {
        return conLin;
    }

    /**
     * 設定 conLin 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConLin(String value) {
        this.conLin = value;
    }

    /**
     * 取得 conTown 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConTown() {
        return conTown;
    }

    /**
     * 設定 conTown 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConTown(String value) {
        this.conTown = value;
    }

    /**
     * 取得 conVill 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConVill() {
        return conVill;
    }

    /**
     * 設定 conVill 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConVill(String value) {
        this.conVill = value;
    }

    /**
     * 取得 conZip 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getConZip() {
        return conZip;
    }

    /**
     * 設定 conZip 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setConZip(String value) {
        this.conZip = value;
    }

    /**
     * 取得 contactName 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContactName() {
        return contactName;
    }

    /**
     * 設定 contactName 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContactName(String value) {
        this.contactName = value;
    }

    /**
     * 取得 contactTel 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContactTel() {
        return contactTel;
    }

    /**
     * 設定 contactTel 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContactTel(String value) {
        this.contactTel = value;
    }

    /**
     * 取得 cripLevel 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCripLevel() {
        return cripLevel;
    }

    /**
     * 設定 cripLevel 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCripLevel(String value) {
        this.cripLevel = value;
    }

    /**
     * 取得 cripType 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCripType() {
        return cripType;
    }

    /**
     * 設定 cripType 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCripType(String value) {
        this.cripType = value;
    }

    /**
     * 取得 docCode 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocCode() {
        return docCode;
    }

    /**
     * 設定 docCode 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocCode(String value) {
        this.docCode = value;
    }

    /**
     * 取得 docOther 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocOther() {
        return docOther;
    }

    /**
     * 設定 docOther 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocOther(String value) {
        this.docOther = value;
    }

    /**
     * 取得 docokDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDocokDate() {
        return docokDate;
    }

    /**
     * 設定 docokDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDocokDate(String value) {
        this.docokDate = value;
    }

    /**
     * 取得 drawAcctno 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDrawAcctno() {
        return drawAcctno;
    }

    /**
     * 設定 drawAcctno 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDrawAcctno(String value) {
        this.drawAcctno = value;
    }

    /**
     * 取得 drawBankno 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDrawBankno() {
        return drawBankno;
    }

    /**
     * 設定 drawBankno 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDrawBankno(String value) {
        this.drawBankno = value;
    }

    /**
     * 取得 drawId 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDrawId() {
        return drawId;
    }

    /**
     * 設定 drawId 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDrawId(String value) {
        this.drawId = value;
    }

    /**
     * 取得 drawName 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDrawName() {
        return drawName;
    }

    /**
     * 設定 drawName 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDrawName(String value) {
        this.drawName = value;
    }

    /**
     * 取得 fromCityno 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFromCityno() {
        return fromCityno;
    }

    /**
     * 設定 fromCityno 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFromCityno(String value) {
        this.fromCityno = value;
    }

    /**
     * 取得 fromTownno 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFromTownno() {
        return fromTownno;
    }

    /**
     * 設定 fromTownno 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFromTownno(String value) {
        this.fromTownno = value;
    }

    /**
     * 取得 helpNature 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHelpNature() {
        return helpNature;
    }

    /**
     * 設定 helpNature 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHelpNature(String value) {
        this.helpNature = value;
    }

    /**
     * 取得 helpStatus 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHelpStatus() {
        return helpStatus;
    }

    /**
     * 設定 helpStatus 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHelpStatus(String value) {
        this.helpStatus = value;
    }

    /**
     * 取得 helpType 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHelpType() {
        return helpType;
    }

    /**
     * 設定 helpType 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHelpType(String value) {
        this.helpType = value;
    }

    /**
     * 取得 helped 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHelped() {
        return helped;
    }

    /**
     * 設定 helped 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHelped(String value) {
        this.helped = value;
    }

    /**
     * 取得 houseNo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHouseNo() {
        return houseNo;
    }

    /**
     * 設定 houseNo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHouseNo(String value) {
        this.houseNo = value;
    }

    /**
     * 取得 idCode 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdCode() {
        return idCode;
    }

    /**
     * 設定 idCode 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdCode(String value) {
        this.idCode = value;
    }

    /**
     * 取得 idName 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdName() {
        return idName;
    }

    /**
     * 設定 idName 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdName(String value) {
        this.idName = value;
    }

    /**
     * 取得 idNo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdNo() {
        return idNo;
    }

    /**
     * 設定 idNo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdNo(String value) {
        this.idNo = value;
    }

    /**
     * 取得 idRel 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdRel() {
        return idRel;
    }

    /**
     * 設定 idRel 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdRel(String value) {
        this.idRel = value;
    }

    /**
     * 取得 idTel 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdTel() {
        return idTel;
    }

    /**
     * 設定 idTel 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdTel(String value) {
        this.idTel = value;
    }

    /**
     * 取得 identDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdentDate() {
        return identDate;
    }

    /**
     * 設定 identDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIdentDate(String value) {
        this.identDate = value;
    }

    /**
     * 取得 inDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInDate() {
        return inDate;
    }

    /**
     * 設定 inDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInDate(String value) {
        this.inDate = value;
    }

    /**
     * 取得 item 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getItem() {
        return item;
    }

    /**
     * 設定 item 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setItem(String value) {
        this.item = value;
    }

    /**
     * 取得 jobCode 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getJobCode() {
        return jobCode;
    }

    /**
     * 設定 jobCode 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setJobCode(String value) {
        this.jobCode = value;
    }

    /**
     * 取得 jobDesc 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getJobDesc() {
        return jobDesc;
    }

    /**
     * 設定 jobDesc 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setJobDesc(String value) {
        this.jobDesc = value;
    }

    /**
     * 取得 leaseArea 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLeaseArea() {
        return leaseArea;
    }

    /**
     * 設定 leaseArea 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLeaseArea(String value) {
        this.leaseArea = value;
    }

    /**
     * 取得 leaseEdate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLeaseEdate() {
        return leaseEdate;
    }

    /**
     * 設定 leaseEdate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLeaseEdate(String value) {
        this.leaseEdate = value;
    }

    /**
     * 取得 leaseMny 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLeaseMny() {
        return leaseMny;
    }

    /**
     * 設定 leaseMny 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLeaseMny(String value) {
        this.leaseMny = value;
    }

    /**
     * 取得 leeaseAddr 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLeeaseAddr() {
        return leeaseAddr;
    }

    /**
     * 設定 leeaseAddr 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLeeaseAddr(String value) {
        this.leeaseAddr = value;
    }

    /**
     * 取得 leeaseCity 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLeeaseCity() {
        return leeaseCity;
    }

    /**
     * 設定 leeaseCity 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLeeaseCity(String value) {
        this.leeaseCity = value;
    }

    /**
     * 取得 leeaseLin 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLeeaseLin() {
        return leeaseLin;
    }

    /**
     * 設定 leeaseLin 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLeeaseLin(String value) {
        this.leeaseLin = value;
    }

    /**
     * 取得 leeaseTown 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLeeaseTown() {
        return leeaseTown;
    }

    /**
     * 設定 leeaseTown 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLeeaseTown(String value) {
        this.leeaseTown = value;
    }

    /**
     * 取得 leeaseVill 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLeeaseVill() {
        return leeaseVill;
    }

    /**
     * 設定 leeaseVill 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLeeaseVill(String value) {
        this.leeaseVill = value;
    }

    /**
     * 取得 leeaseZip 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLeeaseZip() {
        return leeaseZip;
    }

    /**
     * 設定 leeaseZip 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLeeaseZip(String value) {
        this.leeaseZip = value;
    }

    /**
     * 取得 liveCityno 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLiveCityno() {
        return liveCityno;
    }

    /**
     * 設定 liveCityno 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLiveCityno(String value) {
        this.liveCityno = value;
    }

    /**
     * 取得 liveDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLiveDate() {
        return liveDate;
    }

    /**
     * 設定 liveDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLiveDate(String value) {
        this.liveDate = value;
    }

    /**
     * 取得 liveMemo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLiveMemo() {
        return liveMemo;
    }

    /**
     * 設定 liveMemo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLiveMemo(String value) {
        this.liveMemo = value;
    }

    /**
     * 取得 liveStatus 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLiveStatus() {
        return liveStatus;
    }

    /**
     * 設定 liveStatus 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLiveStatus(String value) {
        this.liveStatus = value;
    }

    /**
     * 取得 liveTownno 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLiveTownno() {
        return liveTownno;
    }

    /**
     * 設定 liveTownno 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLiveTownno(String value) {
        this.liveTownno = value;
    }

    /**
     * 取得 lived 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLived() {
        return lived;
    }

    /**
     * 設定 lived 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLived(String value) {
        this.lived = value;
    }

    /**
     * 取得 lowIncome 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLowIncome() {
        return lowIncome;
    }

    /**
     * 設定 lowIncome 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLowIncome(String value) {
        this.lowIncome = value;
    }

    /**
     * 取得 marry 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMarry() {
        return marry;
    }

    /**
     * 設定 marry 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMarry(String value) {
        this.marry = value;
    }

    /**
     * 取得 memo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMemo() {
        return memo;
    }

    /**
     * 設定 memo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMemo(String value) {
        this.memo = value;
    }

    /**
     * 取得 mobile1 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMobile1() {
        return mobile1;
    }

    /**
     * 設定 mobile1 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMobile1(String value) {
        this.mobile1 = value;
    }

    /**
     * 取得 mobile2 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMobile2() {
        return mobile2;
    }

    /**
     * 設定 mobile2 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMobile2(String value) {
        this.mobile2 = value;
    }

    /**
     * 取得 moveinDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getMoveinDate() {
        return moveinDate;
    }

    /**
     * 設定 moveinDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setMoveinDate(String value) {
        this.moveinDate = value;
    }

    /**
     * 取得 nation 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNation() {
        return nation;
    }

    /**
     * 設定 nation 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNation(String value) {
        this.nation = value;
    }

    /**
     * 取得 nojobCode 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNojobCode() {
        return nojobCode;
    }

    /**
     * 設定 nojobCode 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNojobCode(String value) {
        this.nojobCode = value;
    }

    /**
     * 取得 nojobDesc 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNojobDesc() {
        return nojobDesc;
    }

    /**
     * 設定 nojobDesc 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNojobDesc(String value) {
        this.nojobDesc = value;
    }

    /**
     * 取得 orgCode 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOrgCode() {
        return orgCode;
    }

    /**
     * 設定 orgCode 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOrgCode(String value) {
        this.orgCode = value;
    }

    /**
     * 取得 otherHouse 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOtherHouse() {
        return otherHouse;
    }

    /**
     * 設定 otherHouse 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOtherHouse(String value) {
        this.otherHouse = value;
    }

    /**
     * 取得 position 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPosition() {
        return position;
    }

    /**
     * 設定 position 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPosition(String value) {
        this.position = value;
    }

    /**
     * 取得 reidentYm 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getReidentYm() {
        return reidentYm;
    }

    /**
     * 設定 reidentYm 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setReidentYm(String value) {
        this.reidentYm = value;
    }

    /**
     * 取得 remark 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRemark() {
        return remark;
    }

    /**
     * 設定 remark 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRemark(String value) {
        this.remark = value;
    }

    /**
     * 取得 sex 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSex() {
        return sex;
    }

    /**
     * 設定 sex 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSex(String value) {
        this.sex = value;
    }

    /**
     * 取得 socType 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSocType() {
        return socType;
    }

    /**
     * 設定 socType 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSocType(String value) {
        this.socType = value;
    }

    /**
     * 取得 standYear 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStandYear() {
        return standYear;
    }

    /**
     * 設定 standYear 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStandYear(String value) {
        this.standYear = value;
    }

    /**
     * 取得 tel1 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTel1() {
        return tel1;
    }

    /**
     * 設定 tel1 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTel1(String value) {
        this.tel1 = value;
    }

    /**
     * 取得 tel2 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTel2() {
        return tel2;
    }

    /**
     * 設定 tel2 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTel2(String value) {
        this.tel2 = value;
    }

    /**
     * 取得 telYn 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTelYn() {
        return telYn;
    }

    /**
     * 設定 telYn 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTelYn(String value) {
        this.telYn = value;
    }

    /**
     * 取得 workAblt 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWorkAblt() {
        return workAblt;
    }

    /**
     * 設定 workAblt 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWorkAblt(String value) {
        this.workAblt = value;
    }

    /**
     * 取得 zapAddr 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZapAddr() {
        return zapAddr;
    }

    /**
     * 設定 zapAddr 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZapAddr(String value) {
        this.zapAddr = value;
    }

    /**
     * 取得 zapCity 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZapCity() {
        return zapCity;
    }

    /**
     * 設定 zapCity 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZapCity(String value) {
        this.zapCity = value;
    }

    /**
     * 取得 zapLin 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZapLin() {
        return zapLin;
    }

    /**
     * 設定 zapLin 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZapLin(String value) {
        this.zapLin = value;
    }

    /**
     * 取得 zapTown 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZapTown() {
        return zapTown;
    }

    /**
     * 設定 zapTown 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZapTown(String value) {
        this.zapTown = value;
    }

    /**
     * 取得 zapVill 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZapVill() {
        return zapVill;
    }

    /**
     * 設定 zapVill 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZapVill(String value) {
        this.zapVill = value;
    }

    /**
     * 取得 zapZip 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getZapZip() {
        return zapZip;
    }

    /**
     * 設定 zapZip 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setZapZip(String value) {
        this.zapZip = value;
    }

}
