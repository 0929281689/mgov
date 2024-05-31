
package com.tist.ws.nap;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>addAppNap complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="addAppNap"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="sessionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="appNap" type="{http://nap.mohw.gov.tw/services}appNap" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "addAppNap", propOrder = {
    "sessionId",
    "appNap"
})
public class AddAppNap {

    protected String sessionId;
    protected AppNap appNap;

    /**
     * 取得 sessionId 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSessionId() {
        return sessionId;
    }

    /**
     * 設定 sessionId 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSessionId(String value) {
        this.sessionId = value;
    }

    /**
     * 取得 appNap 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link AppNap }
     *     
     */
    public AppNap getAppNap() {
        return appNap;
    }

    /**
     * 設定 appNap 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link AppNap }
     *     
     */
    public void setAppNap(AppNap value) {
        this.appNap = value;
    }

}
