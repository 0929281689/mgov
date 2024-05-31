
package com.tist.ws.icf;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>noticeFilter complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="noticeFilter"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="qchk_date1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qchk_date2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qcname" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qdoc_date1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qdoc_date2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qid_no" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qimport_date1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qimport_date2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qissue_date1" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qissue_date2" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qzap_city" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qzap_town" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="qzap_vill" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "noticeFilter", propOrder = {
    "qchkDate1",
    "qchkDate2",
    "qcname",
    "qdocDate1",
    "qdocDate2",
    "qidNo",
    "qimportDate1",
    "qimportDate2",
    "qissueDate1",
    "qissueDate2",
    "qzapCity",
    "qzapTown",
    "qzapVill"
})
public class NoticeFilter {

    @XmlElement(name = "qchk_date1")
    protected String qchkDate1;
    @XmlElement(name = "qchk_date2")
    protected String qchkDate2;
    protected String qcname;
    @XmlElement(name = "qdoc_date1")
    protected String qdocDate1;
    @XmlElement(name = "qdoc_date2")
    protected String qdocDate2;
    @XmlElement(name = "qid_no")
    protected String qidNo;
    @XmlElement(name = "qimport_date1")
    protected String qimportDate1;
    @XmlElement(name = "qimport_date2")
    protected String qimportDate2;
    @XmlElement(name = "qissue_date1")
    protected String qissueDate1;
    @XmlElement(name = "qissue_date2")
    protected String qissueDate2;
    @XmlElement(name = "qzap_city")
    protected String qzapCity;
    @XmlElement(name = "qzap_town")
    protected String qzapTown;
    @XmlElement(name = "qzap_vill")
    protected String qzapVill;

    /**
     * 取得 qchkDate1 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQchkDate1() {
        return qchkDate1;
    }

    /**
     * 設定 qchkDate1 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQchkDate1(String value) {
        this.qchkDate1 = value;
    }

    /**
     * 取得 qchkDate2 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQchkDate2() {
        return qchkDate2;
    }

    /**
     * 設定 qchkDate2 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQchkDate2(String value) {
        this.qchkDate2 = value;
    }

    /**
     * 取得 qcname 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQcname() {
        return qcname;
    }

    /**
     * 設定 qcname 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQcname(String value) {
        this.qcname = value;
    }

    /**
     * 取得 qdocDate1 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQdocDate1() {
        return qdocDate1;
    }

    /**
     * 設定 qdocDate1 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQdocDate1(String value) {
        this.qdocDate1 = value;
    }

    /**
     * 取得 qdocDate2 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQdocDate2() {
        return qdocDate2;
    }

    /**
     * 設定 qdocDate2 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQdocDate2(String value) {
        this.qdocDate2 = value;
    }

    /**
     * 取得 qidNo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQidNo() {
        return qidNo;
    }

    /**
     * 設定 qidNo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQidNo(String value) {
        this.qidNo = value;
    }

    /**
     * 取得 qimportDate1 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQimportDate1() {
        return qimportDate1;
    }

    /**
     * 設定 qimportDate1 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQimportDate1(String value) {
        this.qimportDate1 = value;
    }

    /**
     * 取得 qimportDate2 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQimportDate2() {
        return qimportDate2;
    }

    /**
     * 設定 qimportDate2 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQimportDate2(String value) {
        this.qimportDate2 = value;
    }

    /**
     * 取得 qissueDate1 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQissueDate1() {
        return qissueDate1;
    }

    /**
     * 設定 qissueDate1 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQissueDate1(String value) {
        this.qissueDate1 = value;
    }

    /**
     * 取得 qissueDate2 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQissueDate2() {
        return qissueDate2;
    }

    /**
     * 設定 qissueDate2 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQissueDate2(String value) {
        this.qissueDate2 = value;
    }

    /**
     * 取得 qzapCity 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQzapCity() {
        return qzapCity;
    }

    /**
     * 設定 qzapCity 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQzapCity(String value) {
        this.qzapCity = value;
    }

    /**
     * 取得 qzapTown 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQzapTown() {
        return qzapTown;
    }

    /**
     * 設定 qzapTown 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQzapTown(String value) {
        this.qzapTown = value;
    }

    /**
     * 取得 qzapVill 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getQzapVill() {
        return qzapVill;
    }

    /**
     * 設定 qzapVill 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setQzapVill(String value) {
        this.qzapVill = value;
    }

}
