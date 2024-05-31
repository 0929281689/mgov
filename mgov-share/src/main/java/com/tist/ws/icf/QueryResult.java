
package com.tist.ws.icf;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>queryResult complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="queryResult"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://grds.sfaa.gov.tw/api}result"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="dcNotice" type="{http://grds.sfaa.gov.tw/api}dcReplaceNotice" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "queryResult", propOrder = {
    "dcNotice"
})
public class QueryResult
    extends Result
{

    @XmlElement(nillable = true)
    protected List<DcReplaceNotice> dcNotice;

    /**
     * Gets the value of the dcNotice property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the dcNotice property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getDcNotice().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link DcReplaceNotice }
     * 
     * 
     */
    public List<DcReplaceNotice> getDcNotice() {
        if (dcNotice == null) {
            dcNotice = new ArrayList<DcReplaceNotice>();
        }
        return this.dcNotice;
    }

}
