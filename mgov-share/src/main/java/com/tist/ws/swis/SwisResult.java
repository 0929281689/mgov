
package com.tist.ws.swis;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>swisResult complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="swisResult"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://swis.sfaa.gov.tw/services}result"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="statusList" type="{http://swis.sfaa.gov.tw/services}swisStatus" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "swisResult", propOrder = {
    "statusList"
})
public class SwisResult
    extends Result
{

    @XmlElement(nillable = true)
    protected List<SwisStatus> statusList;

    /**
     * Gets the value of the statusList property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the statusList property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getStatusList().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link SwisStatus }
     * 
     * 
     */
    public List<SwisStatus> getStatusList() {
        if (statusList == null) {
            statusList = new ArrayList<SwisStatus>();
        }
        return this.statusList;
    }

}
