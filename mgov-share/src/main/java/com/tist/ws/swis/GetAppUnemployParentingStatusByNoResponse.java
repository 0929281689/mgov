
package com.tist.ws.swis;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>getAppUnemployParentingStatusByNoResponse complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="getAppUnemployParentingStatusByNoResponse"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="statusResult" type="{http://swis.sfaa.gov.tw/services}statusResult" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "getAppUnemployParentingStatusByNoResponse", propOrder = {
    "statusResult"
})
public class GetAppUnemployParentingStatusByNoResponse {

    protected StatusResult statusResult;

    /**
     * 取得 statusResult 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link StatusResult }
     *     
     */
    public StatusResult getStatusResult() {
        return statusResult;
    }

    /**
     * 設定 statusResult 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link StatusResult }
     *     
     */
    public void setStatusResult(StatusResult value) {
        this.statusResult = value;
    }

}
