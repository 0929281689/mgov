
package com.tist.ws.icf;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;


/**
 * <p>appDpp complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="appDpp"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://grds.sfaa.gov.tw/api}appHelp"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="appKind" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="carNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="carType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="checkDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="cripLevel" type="{http://grds.sfaa.gov.tw/api}cripLevelType" minOccurs="0"/&gt;
 *         &lt;element name="cripPerson" type="{http://grds.sfaa.gov.tw/api}appPerson" minOccurs="0"/&gt;
 *         &lt;element name="cripType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="dealKind" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="expireDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="getWay" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="govDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="govDoc" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="identDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="licenseNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="obtainIcf" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="parkingPermitNo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="reidentYm" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="relation" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="stopCode" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="stopDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *         &lt;element name="validDate" type="{http://www.w3.org/2001/XMLSchema}dateTime" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "appDpp", propOrder = {
    "appKind",
    "carNo",
    "carType",
    "checkDate",
    "cripLevel",
    "cripPerson",
    "cripType",
    "dealKind",
    "expireDate",
    "getWay",
    "govDate",
    "govDoc",
    "identDate",
    "licenseNo",
    "obtainIcf",
    "parkingPermitNo",
    "reidentYm",
    "relation",
    "stopCode",
    "stopDate",
    "validDate"
})
public class AppDpp
    extends AppHelp
{

    protected String appKind;
    protected String carNo;
    protected String carType;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar checkDate;
    @XmlSchemaType(name = "string")
    protected CripLevelType cripLevel;
    protected AppPerson cripPerson;
    protected String cripType;
    protected String dealKind;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar expireDate;
    protected String getWay;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar govDate;
    protected String govDoc;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar identDate;
    protected String licenseNo;
    protected Boolean obtainIcf;
    protected String parkingPermitNo;
    protected String reidentYm;
    protected String relation;
    protected String stopCode;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar stopDate;
    @XmlSchemaType(name = "dateTime")
    protected XMLGregorianCalendar validDate;

    /**
     * 取得 appKind 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAppKind() {
        return appKind;
    }

    /**
     * 設定 appKind 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAppKind(String value) {
        this.appKind = value;
    }

    /**
     * 取得 carNo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCarNo() {
        return carNo;
    }

    /**
     * 設定 carNo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCarNo(String value) {
        this.carNo = value;
    }

    /**
     * 取得 carType 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCarType() {
        return carType;
    }

    /**
     * 設定 carType 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCarType(String value) {
        this.carType = value;
    }

    /**
     * 取得 checkDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getCheckDate() {
        return checkDate;
    }

    /**
     * 設定 checkDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setCheckDate(XMLGregorianCalendar value) {
        this.checkDate = value;
    }

    /**
     * 取得 cripLevel 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link CripLevelType }
     *     
     */
    public CripLevelType getCripLevel() {
        return cripLevel;
    }

    /**
     * 設定 cripLevel 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link CripLevelType }
     *     
     */
    public void setCripLevel(CripLevelType value) {
        this.cripLevel = value;
    }

    /**
     * 取得 cripPerson 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link AppPerson }
     *     
     */
    public AppPerson getCripPerson() {
        return cripPerson;
    }

    /**
     * 設定 cripPerson 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link AppPerson }
     *     
     */
    public void setCripPerson(AppPerson value) {
        this.cripPerson = value;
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
     * 取得 dealKind 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDealKind() {
        return dealKind;
    }

    /**
     * 設定 dealKind 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDealKind(String value) {
        this.dealKind = value;
    }

    /**
     * 取得 expireDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getExpireDate() {
        return expireDate;
    }

    /**
     * 設定 expireDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setExpireDate(XMLGregorianCalendar value) {
        this.expireDate = value;
    }

    /**
     * 取得 getWay 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGetWay() {
        return getWay;
    }

    /**
     * 設定 getWay 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGetWay(String value) {
        this.getWay = value;
    }

    /**
     * 取得 govDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getGovDate() {
        return govDate;
    }

    /**
     * 設定 govDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setGovDate(XMLGregorianCalendar value) {
        this.govDate = value;
    }

    /**
     * 取得 govDoc 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getGovDoc() {
        return govDoc;
    }

    /**
     * 設定 govDoc 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setGovDoc(String value) {
        this.govDoc = value;
    }

    /**
     * 取得 identDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getIdentDate() {
        return identDate;
    }

    /**
     * 設定 identDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setIdentDate(XMLGregorianCalendar value) {
        this.identDate = value;
    }

    /**
     * 取得 licenseNo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLicenseNo() {
        return licenseNo;
    }

    /**
     * 設定 licenseNo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLicenseNo(String value) {
        this.licenseNo = value;
    }

    /**
     * 取得 obtainIcf 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isObtainIcf() {
        return obtainIcf;
    }

    /**
     * 設定 obtainIcf 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setObtainIcf(Boolean value) {
        this.obtainIcf = value;
    }

    /**
     * 取得 parkingPermitNo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getParkingPermitNo() {
        return parkingPermitNo;
    }

    /**
     * 設定 parkingPermitNo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setParkingPermitNo(String value) {
        this.parkingPermitNo = value;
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
     * 取得 relation 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getRelation() {
        return relation;
    }

    /**
     * 設定 relation 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setRelation(String value) {
        this.relation = value;
    }

    /**
     * 取得 stopCode 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getStopCode() {
        return stopCode;
    }

    /**
     * 設定 stopCode 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setStopCode(String value) {
        this.stopCode = value;
    }

    /**
     * 取得 stopDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getStopDate() {
        return stopDate;
    }

    /**
     * 設定 stopDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setStopDate(XMLGregorianCalendar value) {
        this.stopDate = value;
    }

    /**
     * 取得 validDate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getValidDate() {
        return validDate;
    }

    /**
     * 設定 validDate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setValidDate(XMLGregorianCalendar value) {
        this.validDate = value;
    }

}
