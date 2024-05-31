
package com.tist.ws.icf;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlSeeAlso;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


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
 *         &lt;element name="appDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="appNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="appPerson" type="{http://grds.sfaa.gov.tw/api}appPerson" minOccurs="0"/&gt;
 *         &lt;element name="appYear" type="{http://www.w3.org/2001/XMLSchema}int" minOccurs="0"/&gt;
 *         &lt;element name="docokDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="drawAcctno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawAddr" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawBankno" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawCity" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawLin" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawName" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawTown" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="drawVill" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="houseNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="liveStatus" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="memo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="payType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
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
    "appDate",
    "appNo",
    "appPerson",
    "appYear",
    "docokDate",
    "drawAcctno",
    "drawAddr",
    "drawBankno",
    "drawCity",
    "drawId",
    "drawLin",
    "drawName",
    "drawTown",
    "drawVill",
    "houseNo",
    "liveStatus",
    "memo",
    "payType"
})
@XmlSeeAlso({
    AppDpp.class
})
public abstract class AppHelp {

    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar appDate;
    protected String appNo;
    protected AppPerson appPerson;
    protected Integer appYear;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar docokDate;
    protected String drawAcctno;
    protected String drawAddr;
    protected String drawBankno;
    protected String drawCity;
    protected String drawId;
    protected String drawLin;
    protected String drawName;
    protected String drawTown;
    protected String drawVill;
    protected String houseNo;
    protected String liveStatus;
    protected String memo;
    protected String payType;

    /**
     * 取得 appDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getAppDate() {
        return appDate;
    }

    /**
     * 設定 appDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setAppDate(XMLGregorianCalendar value) {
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
     *     {@link AppPerson }
     *     
     */
    public AppPerson getAppPerson() {
        return appPerson;
    }

    /**
     * 設定 appPerson 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link AppPerson }
     *     
     */
    public void setAppPerson(AppPerson value) {
        this.appPerson = value;
    }

    /**
     * 取得 appYear 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link Integer }
     *     
     */
    public Integer getAppYear() {
        return appYear;
    }

    /**
     * 設定 appYear 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link Integer }
     *     
     */
    public void setAppYear(Integer value) {
        this.appYear = value;
    }

    /**
     * 取得 docokDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getDocokDate() {
        return docokDate;
    }

    /**
     * 設定 docokDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setDocokDate(XMLGregorianCalendar value) {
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
     * 取得 drawAddr 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDrawAddr() {
        return drawAddr;
    }

    /**
     * 設定 drawAddr 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDrawAddr(String value) {
        this.drawAddr = value;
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
     * 取得 drawCity 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDrawCity() {
        return drawCity;
    }

    /**
     * 設定 drawCity 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDrawCity(String value) {
        this.drawCity = value;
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
     * 取得 drawLin 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDrawLin() {
        return drawLin;
    }

    /**
     * 設定 drawLin 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDrawLin(String value) {
        this.drawLin = value;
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
     * 取得 drawTown 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDrawTown() {
        return drawTown;
    }

    /**
     * 設定 drawTown 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDrawTown(String value) {
        this.drawTown = value;
    }

    /**
     * 取得 drawVill 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDrawVill() {
        return drawVill;
    }

    /**
     * 設定 drawVill 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDrawVill(String value) {
        this.drawVill = value;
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

}
