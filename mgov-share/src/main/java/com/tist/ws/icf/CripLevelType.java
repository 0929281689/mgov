
package com.tist.ws.icf;

import javax.xml.bind.annotation.XmlEnum;
import javax.xml.bind.annotation.XmlType;


/**
 * <p>cripLevelType 的 Java 類別.
 * 
 * <p>下列綱要片段會指定此類別中包含的預期內容.
 * <p>
 * <pre>
 * &lt;simpleType name="cripLevelType"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="輕度"/&gt;
 *     &lt;enumeration value="中度"/&gt;
 *     &lt;enumeration value="重度"/&gt;
 *     &lt;enumeration value="極重度"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "cripLevelType")
@XmlEnum
public enum CripLevelType {

    輕度,
    中度,
    重度,
    極重度;

    public String value() {
        return name();
    }

    public static CripLevelType fromValue(String v) {
        return valueOf(v);
    }

}
