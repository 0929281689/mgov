
package com.tist.ws.icf;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>appDc complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="appDc"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://grds.sfaa.gov.tw/api}appPerson"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="agent_date" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="agent_id" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="asite_other" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="asse_site" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_addr" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_birthday" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_cname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_mobile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_rel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_sex" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_status_oth" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_status_oth2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_status_oth3" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="care_tel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="carerel_other" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="carerel_title" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="check_stage" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="cmode_other" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="comm_mode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="cont_addr" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="cont_birthday" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="cont_cname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="cont_mobile" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="cont_rel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="cont_sex" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="cont_tel" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="contrel_other" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="contrel_title" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="crip_reason" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="crip_year" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="family_econstat" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="ident_date" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="initial_date" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="last_hosp" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="lb_uplo_crip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="live_status" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="live_status_oth" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="loc_city" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="loc_town" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="memo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="no_need" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="paper_city" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="paper_lin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="paper_memo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="paper_road" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="paper_town" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="paper_vill" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="paper_zip" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="welfare_econ" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="welfare_need" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "appDc", propOrder = {
    "agentDate",
    "agentId",
    "asiteOther",
    "asseSite",
    "careAddr",
    "careBirthday",
    "careCname",
    "careMobile",
    "careRel",
    "careSex",
    "careStatus",
    "careStatusOth",
    "careStatusOth2",
    "careStatusOth3",
    "careTel",
    "carerelOther",
    "carerelTitle",
    "checkStage",
    "cmodeOther",
    "commMode",
    "contAddr",
    "contBirthday",
    "contCname",
    "contMobile",
    "contRel",
    "contSex",
    "contTel",
    "contrelOther",
    "contrelTitle",
    "cripReason",
    "cripYear",
    "familyEconstat",
    "identDate",
    "initialDate",
    "lastHosp",
    "lbUploCrip",
    "liveStatus",
    "liveStatusOth",
    "locCity",
    "locTown",
    "memo",
    "noNeed",
    "paperCity",
    "paperLin",
    "paperMemo",
    "paperRoad",
    "paperTown",
    "paperVill",
    "paperZip",
    "welfareEcon",
    "welfareNeed"
})
public class AppDc
    extends AppPerson
{

    @XmlElement(name = "agent_date")
    protected String agentDate;
    @XmlElement(name = "agent_id")
    protected String agentId;
    @XmlElement(name = "asite_other")
    protected String asiteOther;
    @XmlElement(name = "asse_site")
    protected String asseSite;
    @XmlElement(name = "care_addr")
    protected String careAddr;
    @XmlElement(name = "care_birthday")
    protected String careBirthday;
    @XmlElement(name = "care_cname")
    protected String careCname;
    @XmlElement(name = "care_mobile")
    protected String careMobile;
    @XmlElement(name = "care_rel")
    protected String careRel;
    @XmlElement(name = "care_sex")
    protected String careSex;
    @XmlElement(name = "care_status")
    protected String careStatus;
    @XmlElement(name = "care_status_oth")
    protected String careStatusOth;
    @XmlElement(name = "care_status_oth2")
    protected String careStatusOth2;
    @XmlElement(name = "care_status_oth3")
    protected String careStatusOth3;
    @XmlElement(name = "care_tel")
    protected String careTel;
    @XmlElement(name = "carerel_other")
    protected String carerelOther;
    @XmlElement(name = "carerel_title")
    protected String carerelTitle;
    @XmlElement(name = "check_stage")
    protected String checkStage;
    @XmlElement(name = "cmode_other")
    protected String cmodeOther;
    @XmlElement(name = "comm_mode")
    protected String commMode;
    @XmlElement(name = "cont_addr")
    protected String contAddr;
    @XmlElement(name = "cont_birthday")
    protected String contBirthday;
    @XmlElement(name = "cont_cname")
    protected String contCname;
    @XmlElement(name = "cont_mobile")
    protected String contMobile;
    @XmlElement(name = "cont_rel")
    protected String contRel;
    @XmlElement(name = "cont_sex")
    protected String contSex;
    @XmlElement(name = "cont_tel")
    protected String contTel;
    @XmlElement(name = "contrel_other")
    protected String contrelOther;
    @XmlElement(name = "contrel_title")
    protected String contrelTitle;
    @XmlElement(name = "crip_reason")
    protected String cripReason;
    @XmlElement(name = "crip_year")
    protected String cripYear;
    @XmlElement(name = "family_econstat")
    protected String familyEconstat;
    @XmlElement(name = "ident_date")
    protected String identDate;
    @XmlElement(name = "initial_date")
    protected String initialDate;
    @XmlElement(name = "last_hosp")
    protected String lastHosp;
    @XmlElement(name = "lb_uplo_crip")
    protected String lbUploCrip;
    @XmlElement(name = "live_status")
    protected String liveStatus;
    @XmlElement(name = "live_status_oth")
    protected String liveStatusOth;
    @XmlElement(name = "loc_city")
    protected String locCity;
    @XmlElement(name = "loc_town")
    protected String locTown;
    protected String memo;
    @XmlElement(name = "no_need")
    protected String noNeed;
    @XmlElement(name = "paper_city")
    protected String paperCity;
    @XmlElement(name = "paper_lin")
    protected String paperLin;
    @XmlElement(name = "paper_memo")
    protected String paperMemo;
    @XmlElement(name = "paper_road")
    protected String paperRoad;
    @XmlElement(name = "paper_town")
    protected String paperTown;
    @XmlElement(name = "paper_vill")
    protected String paperVill;
    @XmlElement(name = "paper_zip")
    protected String paperZip;
    @XmlElement(name = "welfare_econ")
    protected String welfareEcon;
    @XmlElement(name = "welfare_need")
    protected String welfareNeed;

    /**
     * 取得 agentDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgentDate() {
        return agentDate;
    }

    /**
     * 設定 agentDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgentDate(String value) {
        this.agentDate = value;
    }

    /**
     * 取得 agentId 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAgentId() {
        return agentId;
    }

    /**
     * 設定 agentId 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAgentId(String value) {
        this.agentId = value;
    }

    /**
     * 取得 asiteOther 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAsiteOther() {
        return asiteOther;
    }

    /**
     * 設定 asiteOther 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAsiteOther(String value) {
        this.asiteOther = value;
    }

    /**
     * 取得 asseSite 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAsseSite() {
        return asseSite;
    }

    /**
     * 設定 asseSite 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAsseSite(String value) {
        this.asseSite = value;
    }

    /**
     * 取得 careAddr 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareAddr() {
        return careAddr;
    }

    /**
     * 設定 careAddr 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareAddr(String value) {
        this.careAddr = value;
    }

    /**
     * 取得 careBirthday 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareBirthday() {
        return careBirthday;
    }

    /**
     * 設定 careBirthday 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareBirthday(String value) {
        this.careBirthday = value;
    }

    /**
     * 取得 careCname 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareCname() {
        return careCname;
    }

    /**
     * 設定 careCname 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareCname(String value) {
        this.careCname = value;
    }

    /**
     * 取得 careMobile 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareMobile() {
        return careMobile;
    }

    /**
     * 設定 careMobile 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareMobile(String value) {
        this.careMobile = value;
    }

    /**
     * 取得 careRel 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareRel() {
        return careRel;
    }

    /**
     * 設定 careRel 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareRel(String value) {
        this.careRel = value;
    }

    /**
     * 取得 careSex 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareSex() {
        return careSex;
    }

    /**
     * 設定 careSex 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareSex(String value) {
        this.careSex = value;
    }

    /**
     * 取得 careStatus 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareStatus() {
        return careStatus;
    }

    /**
     * 設定 careStatus 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareStatus(String value) {
        this.careStatus = value;
    }

    /**
     * 取得 careStatusOth 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareStatusOth() {
        return careStatusOth;
    }

    /**
     * 設定 careStatusOth 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareStatusOth(String value) {
        this.careStatusOth = value;
    }

    /**
     * 取得 careStatusOth2 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareStatusOth2() {
        return careStatusOth2;
    }

    /**
     * 設定 careStatusOth2 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareStatusOth2(String value) {
        this.careStatusOth2 = value;
    }

    /**
     * 取得 careStatusOth3 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareStatusOth3() {
        return careStatusOth3;
    }

    /**
     * 設定 careStatusOth3 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareStatusOth3(String value) {
        this.careStatusOth3 = value;
    }

    /**
     * 取得 careTel 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCareTel() {
        return careTel;
    }

    /**
     * 設定 careTel 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCareTel(String value) {
        this.careTel = value;
    }

    /**
     * 取得 carerelOther 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCarerelOther() {
        return carerelOther;
    }

    /**
     * 設定 carerelOther 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCarerelOther(String value) {
        this.carerelOther = value;
    }

    /**
     * 取得 carerelTitle 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCarerelTitle() {
        return carerelTitle;
    }

    /**
     * 設定 carerelTitle 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCarerelTitle(String value) {
        this.carerelTitle = value;
    }

    /**
     * 取得 checkStage 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCheckStage() {
        return checkStage;
    }

    /**
     * 設定 checkStage 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCheckStage(String value) {
        this.checkStage = value;
    }

    /**
     * 取得 cmodeOther 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCmodeOther() {
        return cmodeOther;
    }

    /**
     * 設定 cmodeOther 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCmodeOther(String value) {
        this.cmodeOther = value;
    }

    /**
     * 取得 commMode 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCommMode() {
        return commMode;
    }

    /**
     * 設定 commMode 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCommMode(String value) {
        this.commMode = value;
    }

    /**
     * 取得 contAddr 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContAddr() {
        return contAddr;
    }

    /**
     * 設定 contAddr 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContAddr(String value) {
        this.contAddr = value;
    }

    /**
     * 取得 contBirthday 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContBirthday() {
        return contBirthday;
    }

    /**
     * 設定 contBirthday 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContBirthday(String value) {
        this.contBirthday = value;
    }

    /**
     * 取得 contCname 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContCname() {
        return contCname;
    }

    /**
     * 設定 contCname 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContCname(String value) {
        this.contCname = value;
    }

    /**
     * 取得 contMobile 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContMobile() {
        return contMobile;
    }

    /**
     * 設定 contMobile 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContMobile(String value) {
        this.contMobile = value;
    }

    /**
     * 取得 contRel 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContRel() {
        return contRel;
    }

    /**
     * 設定 contRel 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContRel(String value) {
        this.contRel = value;
    }

    /**
     * 取得 contSex 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContSex() {
        return contSex;
    }

    /**
     * 設定 contSex 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContSex(String value) {
        this.contSex = value;
    }

    /**
     * 取得 contTel 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContTel() {
        return contTel;
    }

    /**
     * 設定 contTel 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContTel(String value) {
        this.contTel = value;
    }

    /**
     * 取得 contrelOther 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContrelOther() {
        return contrelOther;
    }

    /**
     * 設定 contrelOther 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContrelOther(String value) {
        this.contrelOther = value;
    }

    /**
     * 取得 contrelTitle 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getContrelTitle() {
        return contrelTitle;
    }

    /**
     * 設定 contrelTitle 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setContrelTitle(String value) {
        this.contrelTitle = value;
    }

    /**
     * 取得 cripReason 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCripReason() {
        return cripReason;
    }

    /**
     * 設定 cripReason 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCripReason(String value) {
        this.cripReason = value;
    }

    /**
     * 取得 cripYear 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCripYear() {
        return cripYear;
    }

    /**
     * 設定 cripYear 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCripYear(String value) {
        this.cripYear = value;
    }

    /**
     * 取得 familyEconstat 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFamilyEconstat() {
        return familyEconstat;
    }

    /**
     * 設定 familyEconstat 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFamilyEconstat(String value) {
        this.familyEconstat = value;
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
     * 取得 initialDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getInitialDate() {
        return initialDate;
    }

    /**
     * 設定 initialDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setInitialDate(String value) {
        this.initialDate = value;
    }

    /**
     * 取得 lastHosp 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLastHosp() {
        return lastHosp;
    }

    /**
     * 設定 lastHosp 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLastHosp(String value) {
        this.lastHosp = value;
    }

    /**
     * 取得 lbUploCrip 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLbUploCrip() {
        return lbUploCrip;
    }

    /**
     * 設定 lbUploCrip 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLbUploCrip(String value) {
        this.lbUploCrip = value;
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
     * 取得 liveStatusOth 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLiveStatusOth() {
        return liveStatusOth;
    }

    /**
     * 設定 liveStatusOth 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLiveStatusOth(String value) {
        this.liveStatusOth = value;
    }

    /**
     * 取得 locCity 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLocCity() {
        return locCity;
    }

    /**
     * 設定 locCity 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLocCity(String value) {
        this.locCity = value;
    }

    /**
     * 取得 locTown 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLocTown() {
        return locTown;
    }

    /**
     * 設定 locTown 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLocTown(String value) {
        this.locTown = value;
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
     * 取得 noNeed 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNoNeed() {
        return noNeed;
    }

    /**
     * 設定 noNeed 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNoNeed(String value) {
        this.noNeed = value;
    }

    /**
     * 取得 paperCity 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaperCity() {
        return paperCity;
    }

    /**
     * 設定 paperCity 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaperCity(String value) {
        this.paperCity = value;
    }

    /**
     * 取得 paperLin 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaperLin() {
        return paperLin;
    }

    /**
     * 設定 paperLin 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaperLin(String value) {
        this.paperLin = value;
    }

    /**
     * 取得 paperMemo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaperMemo() {
        return paperMemo;
    }

    /**
     * 設定 paperMemo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaperMemo(String value) {
        this.paperMemo = value;
    }

    /**
     * 取得 paperRoad 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaperRoad() {
        return paperRoad;
    }

    /**
     * 設定 paperRoad 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaperRoad(String value) {
        this.paperRoad = value;
    }

    /**
     * 取得 paperTown 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaperTown() {
        return paperTown;
    }

    /**
     * 設定 paperTown 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaperTown(String value) {
        this.paperTown = value;
    }

    /**
     * 取得 paperVill 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaperVill() {
        return paperVill;
    }

    /**
     * 設定 paperVill 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaperVill(String value) {
        this.paperVill = value;
    }

    /**
     * 取得 paperZip 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaperZip() {
        return paperZip;
    }

    /**
     * 設定 paperZip 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaperZip(String value) {
        this.paperZip = value;
    }

    /**
     * 取得 welfareEcon 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWelfareEcon() {
        return welfareEcon;
    }

    /**
     * 設定 welfareEcon 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWelfareEcon(String value) {
        this.welfareEcon = value;
    }

    /**
     * 取得 welfareNeed 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getWelfareNeed() {
        return welfareNeed;
    }

    /**
     * 設定 welfareNeed 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setWelfareNeed(String value) {
        this.welfareNeed = value;
    }

}
