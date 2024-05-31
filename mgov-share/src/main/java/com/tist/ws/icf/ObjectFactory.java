
package com.tist.ws.icf;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tist.ws.icf package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _Qws1065_QNAME = new QName("http://grds.sfaa.gov.tw/api", "Qws1065");
    private final static QName _Qws1065Response_QNAME = new QName("http://grds.sfaa.gov.tw/api", "Qws1065Response");
    private final static QName _Qws1070_QNAME = new QName("http://grds.sfaa.gov.tw/api", "Qws1070");
    private final static QName _Qws1070Response_QNAME = new QName("http://grds.sfaa.gov.tw/api", "Qws1070Response");
    private final static QName _Uws1070_QNAME = new QName("http://grds.sfaa.gov.tw/api", "Uws1070");
    private final static QName _Uws1070Response_QNAME = new QName("http://grds.sfaa.gov.tw/api", "Uws1070Response");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tist.ws.icf
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link DcReplaceNotice }
     * 
     */
    public DcReplaceNotice createDcReplaceNotice() {
        return new DcReplaceNotice();
    }

    /**
     * Create an instance of {@link DcReplaceNotice.AcripType }
     * 
     */
    public DcReplaceNotice.AcripType createDcReplaceNoticeAcripType() {
        return new DcReplaceNotice.AcripType();
    }

    /**
     * Create an instance of {@link AppPerson }
     * 
     */
    public AppPerson createAppPerson() {
        return new AppPerson();
    }

    /**
     * Create an instance of {@link AppPerson.AcripType }
     * 
     */
    public AppPerson.AcripType createAppPersonAcripType() {
        return new AppPerson.AcripType();
    }

    /**
     * Create an instance of {@link Qws1065 }
     * 
     */
    public Qws1065 createQws1065() {
        return new Qws1065();
    }

    /**
     * Create an instance of {@link Qws1065Response }
     * 
     */
    public Qws1065Response createQws1065Response() {
        return new Qws1065Response();
    }

    /**
     * Create an instance of {@link Qws1070 }
     * 
     */
    public Qws1070 createQws1070() {
        return new Qws1070();
    }

    /**
     * Create an instance of {@link Qws1070Response }
     * 
     */
    public Qws1070Response createQws1070Response() {
        return new Qws1070Response();
    }

    /**
     * Create an instance of {@link Uws1070 }
     * 
     */
    public Uws1070 createUws1070() {
        return new Uws1070();
    }

    /**
     * Create an instance of {@link Uws1070Response }
     * 
     */
    public Uws1070Response createUws1070Response() {
        return new Uws1070Response();
    }

    /**
     * Create an instance of {@link AppDc }
     * 
     */
    public AppDc createAppDc() {
        return new AppDc();
    }

    /**
     * Create an instance of {@link Result }
     * 
     */
    public Result createResult() {
        return new Result();
    }

    /**
     * Create an instance of {@link NoticeFilter }
     * 
     */
    public NoticeFilter createNoticeFilter() {
        return new NoticeFilter();
    }

    /**
     * Create an instance of {@link QueryResult }
     * 
     */
    public QueryResult createQueryResult() {
        return new QueryResult();
    }

    /**
     * Create an instance of {@link DcQueryFilter }
     * 
     */
    public DcQueryFilter createDcQueryFilter() {
        return new DcQueryFilter();
    }

    /**
     * Create an instance of {@link AppQueryResult }
     * 
     */
    public AppQueryResult createAppQueryResult() {
        return new AppQueryResult();
    }

    /**
     * Create an instance of {@link DcReplaceNotice.AcripType.Entry }
     * 
     */
    public DcReplaceNotice.AcripType.Entry createDcReplaceNoticeAcripTypeEntry() {
        return new DcReplaceNotice.AcripType.Entry();
    }

    /**
     * Create an instance of {@link AppPerson.AcripType.Entry }
     * 
     */
    public AppPerson.AcripType.Entry createAppPersonAcripTypeEntry() {
        return new AppPerson.AcripType.Entry();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Qws1065 }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://grds.sfaa.gov.tw/api", name = "Qws1065")
    public JAXBElement<Qws1065> createQws1065(Qws1065 value) {
        return new JAXBElement<Qws1065>(_Qws1065_QNAME, Qws1065 .class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Qws1065Response }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://grds.sfaa.gov.tw/api", name = "Qws1065Response")
    public JAXBElement<Qws1065Response> createQws1065Response(Qws1065Response value) {
        return new JAXBElement<Qws1065Response>(_Qws1065Response_QNAME, Qws1065Response.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Qws1070 }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://grds.sfaa.gov.tw/api", name = "Qws1070")
    public JAXBElement<Qws1070> createQws1070(Qws1070 value) {
        return new JAXBElement<Qws1070>(_Qws1070_QNAME, Qws1070 .class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Qws1070Response }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://grds.sfaa.gov.tw/api", name = "Qws1070Response")
    public JAXBElement<Qws1070Response> createQws1070Response(Qws1070Response value) {
        return new JAXBElement<Qws1070Response>(_Qws1070Response_QNAME, Qws1070Response.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Uws1070 }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://grds.sfaa.gov.tw/api", name = "Uws1070")
    public JAXBElement<Uws1070> createUws1070(Uws1070 value) {
        return new JAXBElement<Uws1070>(_Uws1070_QNAME, Uws1070 .class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Uws1070Response }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://grds.sfaa.gov.tw/api", name = "Uws1070Response")
    public JAXBElement<Uws1070Response> createUws1070Response(Uws1070Response value) {
        return new JAXBElement<Uws1070Response>(_Uws1070Response_QNAME, Uws1070Response.class, null, value);
    }

}
