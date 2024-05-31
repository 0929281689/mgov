
package com.tist.ws.icf;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Uws1070 complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="Uws1070"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="appDc" type="{http://grds.sfaa.gov.tw/api}appDc" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Uws1070", propOrder = {
    "appDc"
})
public class Uws1070 {

    protected AppDc appDc;

    /**
     * 取得 appDc 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link AppDc }
     *     
     */
    public AppDc getAppDc() {
        return appDc;
    }

    /**
     * 設定 appDc 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link AppDc }
     *     
     */
    public void setAppDc(AppDc value) {
        this.appDc = value;
    }

}
