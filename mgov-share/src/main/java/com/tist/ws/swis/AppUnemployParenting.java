
package com.tist.ws.swis;

import java.util.ArrayList;
import java.util.List;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>appUnemployParenting complex type 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * 
 * <pre>
 * &lt;complexType name="appUnemployParenting"&gt;
 *   &lt;complexContent&gt;
 *     &lt;extension base="{http://swis.sfaa.gov.tw/services}appHelp"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="appPersonObtainEmployment" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *         &lt;element name="children" type="{http://swis.sfaa.gov.tw/services}appHelpPerson" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="mate" type="{http://swis.sfaa.gov.tw/services}appHelpPerson" minOccurs="0"/&gt;
 *         &lt;element name="mateObtainEmployment" type="{http://www.w3.org/2001/XMLSchema}boolean" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/extension&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "appUnemployParenting", propOrder = {
    "appPersonObtainEmployment",
    "children",
    "mate",
    "mateObtainEmployment"
})
public class AppUnemployParenting
    extends AppHelp
{

    protected Boolean appPersonObtainEmployment;
    @XmlElement(nillable = true)
    protected List<AppHelpPerson> children;
    protected AppHelpPerson mate;
    protected Boolean mateObtainEmployment;

    /**
     * 取得 appPersonObtainEmployment 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isAppPersonObtainEmployment() {
        return appPersonObtainEmployment;
    }

    /**
     * 設定 appPersonObtainEmployment 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setAppPersonObtainEmployment(Boolean value) {
        this.appPersonObtainEmployment = value;
    }

    /**
     * Gets the value of the children property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the children property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getChildren().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link AppHelpPerson }
     * 
     * 
     */
    public List<AppHelpPerson> getChildren() {
        if (children == null) {
            children = new ArrayList<AppHelpPerson>();
        }
        return this.children;
    }

    /**
     * 取得 mate 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link AppHelpPerson }
     *     
     */
    public AppHelpPerson getMate() {
        return mate;
    }

    /**
     * 設定 mate 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link AppHelpPerson }
     *     
     */
    public void setMate(AppHelpPerson value) {
        this.mate = value;
    }

    /**
     * 取得 mateObtainEmployment 特性的值.
     * 
     * @return
     *     possible object is
     *     {@link Boolean }
     *     
     */
    public Boolean isMateObtainEmployment() {
        return mateObtainEmployment;
    }

    /**
     * 設定 mateObtainEmployment 特性的值.
     * 
     * @param value
     *     allowed object is
     *     {@link Boolean }
     *     
     */
    public void setMateObtainEmployment(Boolean value) {
        this.mateObtainEmployment = value;
    }

}
