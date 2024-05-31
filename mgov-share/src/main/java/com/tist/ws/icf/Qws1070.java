
package com.tist.ws.icf;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>Qws1070 complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="Qws1070"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="filter" type="{http://grds.sfaa.gov.tw/api}dcQueryFilter" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Qws1070", propOrder = {
    "filter"
})
public class Qws1070 {

    protected DcQueryFilter filter;

    /**
     * 取得 filter 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link DcQueryFilter }
     *     
     */
    public DcQueryFilter getFilter() {
        return filter;
    }

    /**
     * 設定 filter 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link DcQueryFilter }
     *     
     */
    public void setFilter(DcQueryFilter value) {
        this.filter = value;
    }

}
