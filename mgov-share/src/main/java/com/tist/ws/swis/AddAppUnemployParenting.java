
package com.tist.ws.swis;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>addAppUnemployParenting complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="addAppUnemployParenting"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="sessionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="appUnemployParenting" type="{http://swis.sfaa.gov.tw/services}appUnemployParenting" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "addAppUnemployParenting", propOrder = {
    "sessionId",
    "appUnemployParenting"
})
public class AddAppUnemployParenting {

    protected String sessionId;
    protected AppUnemployParenting appUnemployParenting;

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
     * 取得 appUnemployParenting 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link AppUnemployParenting }
     *     
     */
    public AppUnemployParenting getAppUnemployParenting() {
        return appUnemployParenting;
    }

    /**
     * 設定 appUnemployParenting 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link AppUnemployParenting }
     *     
     */
    public void setAppUnemployParenting(AppUnemployParenting value) {
        this.appUnemployParenting = value;
    }

}
