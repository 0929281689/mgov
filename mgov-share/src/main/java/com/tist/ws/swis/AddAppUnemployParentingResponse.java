
package com.tist.ws.swis;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>addAppUnemployParentingResponse complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="addAppUnemployParentingResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="appResult" type="{http://swis.sfaa.gov.tw/services}appResult" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "addAppUnemployParentingResponse", propOrder = {
    "appResult"
})
public class AddAppUnemployParentingResponse {

    protected AppResult appResult;

    /**
     * 取得 appResult 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link AppResult }
     *     
     */
    public AppResult getAppResult() {
        return appResult;
    }

    /**
     * 設定 appResult 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link AppResult }
     *     
     */
    public void setAppResult(AppResult value) {
        this.appResult = value;
    }

}
