
package com.tist.ws.swis;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>appHelp complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="appHelp"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="agreePrivacyPolicy" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="appDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="appNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="appPerson" type="{http://swis.sfaa.gov.tw/services}appHelpPerson" minOccurs="0"/&gt;
 *         &lt;element name="appType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="applicantMemo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="caseCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="caseTown" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="chkStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="docokDate" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawAcctno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawBankno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="houseNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="liveStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="memo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="payType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="socialWorkersMemo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="villHeadMemo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "appHelp", propOrder = {
    "agreePrivacyPolicy",
    "appDate",
    "appNo",
    "appPerson",
    "appType",
    "applicantMemo",
    "caseCity",
    "caseTown",
    "chkStatus",
    "docokDate",
    "drawAcctno",
    "drawBankno",
    "drawId",
    "drawName",
    "houseNo",
    "liveStatus",
    "memo",
    "payType",
    "socialWorkersMemo",
    "villHeadMemo"
})
@XmlSeeAlso({
    AppSwis.class,
    AppUnemployParenting.class
})
public abstract class AppHelp {

    protected Boolean agreePrivacyPolicy;
    protected String appDate;
    protected String appNo;
    protected AppHelpPerson appPerson;
    protected String appType;
    protected String applicantMemo;
    protected String caseCity;
    protected String caseTown;
    protected String chkStatus;
    protected String docokDate;
    protected String drawAcctno;
    protected String drawBankno;
    protected String drawId;
    protected String drawName;
    protected String houseNo;
    protected String liveStatus;
    protected String memo;
    protected String payType;
    protected String socialWorkersMemo;
    protected String villHeadMemo;

    /**
     * 取得 agreePrivacyPolicy 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAgreePrivacyPolicy() {
        return agreePrivacyPolicy;
    }

    /**
     * 設定 agreePrivacyPolicy 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAgreePrivacyPolicy(Boolean value) {
        this.agreePrivacyPolicy = value;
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
     * 取得 appNo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAppNo() {
        return appNo;
    }

    /**
     * 設定 appNo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAppNo(String value) {
        this.appNo = value;
    }

    /**
     * 取得 appPerson 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link AppHelpPerson }
     *     
     */
    public AppHelpPerson getAppPerson() {
        return appPerson;
    }

    /**
     * 設定 appPerson 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link AppHelpPerson }
     *     
     */
    public void setAppPerson(AppHelpPerson value) {
        this.appPerson = value;
    }

    /**
     * 取得 appType 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAppType() {
        return appType;
    }

    /**
     * 設定 appType 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAppType(String value) {
        this.appType = value;
    }

    /**
     * 取得 applicantMemo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getApplicantMemo() {
        return applicantMemo;
    }

    /**
     * 設定 applicantMemo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setApplicantMemo(String value) {
        this.applicantMemo = value;
    }

    /**
     * 取得 caseCity 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCaseCity() {
        return caseCity;
    }

    /**
     * 設定 caseCity 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCaseCity(String value) {
        this.caseCity = value;
    }

    /**
     * 取得 caseTown 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCaseTown() {
        return caseTown;
    }

    /**
     * 設定 caseTown 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCaseTown(String value) {
        this.caseTown = value;
    }

    /**
     * 取得 chkStatus 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getChkStatus() {
        return chkStatus;
    }

    /**
     * 設定 chkStatus 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setChkStatus(String value) {
        this.chkStatus = value;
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
     * 取得 payType 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPayType() {
        return payType;
    }

    /**
     * 設定 payType 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPayType(String value) {
        this.payType = value;
    }

    /**
     * 取得 socialWorkersMemo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSocialWorkersMemo() {
        return socialWorkersMemo;
    }

    /**
     * 設定 socialWorkersMemo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSocialWorkersMemo(String value) {
        this.socialWorkersMemo = value;
    }

    /**
     * 取得 villHeadMemo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getVillHeadMemo() {
        return villHeadMemo;
    }

    /**
     * 設定 villHeadMemo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setVillHeadMemo(String value) {
        this.villHeadMemo = value;
    }

}
