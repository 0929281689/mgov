
package com.tist.ws.icf;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Qws1065Response complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="Qws1065Response"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="DcReplaceNotices" type="{http://grds.sfaa.gov.tw/api}queryResult" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Qws1065Response", propOrder = {
    "dcReplaceNotices"
})
public class Qws1065Response {

    @XmlElement(name = "DcReplaceNotices")
    protected QueryResult dcReplaceNotices;

    /**
     * 取得 dcReplaceNotices 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link QueryResult }
     *     
     */
    public QueryResult getDcReplaceNotices() {
        return dcReplaceNotices;
    }

    /**
     * 設定 dcReplaceNotices 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link QueryResult }
     *     
     */
    public void setDcReplaceNotices(QueryResult value) {
        this.dcReplaceNotices = value;
    }

}
