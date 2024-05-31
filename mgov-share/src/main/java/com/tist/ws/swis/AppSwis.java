
package com.tist.ws.swis;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>appSwis complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="appSwis"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://swis.sfaa.gov.tw/services}appHelp"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="helpMemo" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="helpReasons" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="standYear" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="swisType" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "appSwis", propOrder = {
    "helpMemo",
    "helpReasons",
    "standYear",
    "swisType"
})
public class AppSwis
    extends AppHelp
{

    protected String helpMemo;
    @XmlElement(nillable = true)
    protected List<String> helpReasons;
    protected String standYear;
    protected String swisType;

    /**
     * 取得 helpMemo 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHelpMemo() {
        return helpMemo;
    }

    /**
     * 設定 helpMemo 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHelpMemo(String value) {
        this.helpMemo = value;
    }

    /**
     * Gets the value of the helpReasons property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the helpReasons property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getHelpReasons().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     */
    public List<String> getHelpReasons() {
        if (helpReasons == null) {
            helpReasons = new ArrayList<String>();
        }
        return this.helpReasons;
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
     * 取得 swisType 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSwisType() {
        return swisType;
    }

    /**
     * 設定 swisType 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSwisType(String value) {
        this.swisType = value;
    }

}
