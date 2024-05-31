
package com.tist.ws.nap;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>appNap complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="appNap"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://nap.mohw.gov.tw/services}appHelp"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="aborigine" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="salutation" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "appNap", propOrder = {
    "aborigine",
    "salutation"
})
public class AppNap
    extends AppHelp
{

    protected Boolean aborigine;
    protected String salutation;

    /**
     * 取得 aborigine 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAborigine() {
        return aborigine;
    }

    /**
     * 設定 aborigine 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAborigine(Boolean value) {
        this.aborigine = value;
    }

    /**
     * 取得 salutation 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSalutation() {
        return salutation;
    }

    /**
     * 設定 salutation 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSalutation(String value) {
        this.salutation = value;
    }

}
