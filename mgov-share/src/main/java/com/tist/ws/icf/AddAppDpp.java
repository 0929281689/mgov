
package com.tist.ws.icf;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>addAppDpp complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="addAppDpp"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="sessionId" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element name="appDpp" type="{http://grds.sfaa.gov.tw/api}appDpp" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "addAppDpp", propOrder = {
    "sessionId",
    "appDpp"
})
public class AddAppDpp {

    protected String sessionId;
    protected AppDpp appDpp;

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
     * 取得 appDpp 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link AppDpp }
     *     
     */
    public AppDpp getAppDpp() {
        return appDpp;
    }

    /**
     * 設定 appDpp 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link AppDpp }
     *     
     */
    public void setAppDpp(AppDpp value) {
        this.appDpp = value;
    }

}
