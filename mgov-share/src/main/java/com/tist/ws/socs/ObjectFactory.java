
package com.tist.ws.socs;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tist.ws.socs package. 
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

    private final static QName _AddNewCase_QNAME = new QName("http://swis.mohw.gov.tw/socs/", "AddNewCase");
    private final static QName _AddNewCaseResponse_QNAME = new QName("http://swis.mohw.gov.tw/socs/", "AddNewCaseResponse");
    private final static QName _LoginVerification_QNAME = new QName("http://swis.mohw.gov.tw/socs/", "LoginVerification");
    private final static QName _LoginVerificationResponse_QNAME = new QName("http://swis.mohw.gov.tw/socs/", "LoginVerificationResponse");
    private final static QName _QueryAppNoStatus_QNAME = new QName("http://swis.mohw.gov.tw/socs/", "QueryAppNoStatus");
    private final static QName _QueryAppNoStatusResponse_QNAME = new QName("http://swis.mohw.gov.tw/socs/", "QueryAppNoStatusResponse");
    private final static QName _QueryPersonSoc_QNAME = new QName("http://swis.mohw.gov.tw/socs/", "QueryPersonSoc");
    private final static QName _QueryPersonSocResponse_QNAME = new QName("http://swis.mohw.gov.tw/socs/", "QueryPersonSocResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tist.ws.socs
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AddNewCase }
     * 
     */
    public AddNewCase createAddNewCase() {
        return new AddNewCase();
    }

    /**
     * Create an instance of {@link AddNewCaseResponse }
     * 
     */
    public AddNewCaseResponse createAddNewCaseResponse() {
        return new AddNewCaseResponse();
    }

    /**
     * Create an instance of {@link LoginVerification }
     * 
     */
    public LoginVerification createLoginVerification() {
        return new LoginVerification();
    }

    /**
     * Create an instance of {@link LoginVerificationResponse }
     * 
     */
    public LoginVerificationResponse createLoginVerificationResponse() {
        return new LoginVerificationResponse();
    }

    /**
     * Create an instance of {@link QueryAppNoStatus }
     * 
     */
    public QueryAppNoStatus createQueryAppNoStatus() {
        return new QueryAppNoStatus();
    }

    /**
     * Create an instance of {@link QueryAppNoStatusResponse }
     * 
     */
    public QueryAppNoStatusResponse createQueryAppNoStatusResponse() {
        return new QueryAppNoStatusResponse();
    }

    /**
     * Create an instance of {@link QueryPersonSoc }
     * 
     */
    public QueryPersonSoc createQueryPersonSoc() {
        return new QueryPersonSoc();
    }

    /**
     * Create an instance of {@link QueryPersonSocResponse }
     * 
     */
    public QueryPersonSocResponse createQueryPersonSocResponse() {
        return new QueryPersonSocResponse();
    }

    /**
     * Create an instance of {@link QueryForm }
     * 
     */
    public QueryForm createQueryForm() {
        return new QueryForm();
    }

    /**
     * Create an instance of {@link QueryResult }
     * 
     */
    public QueryResult createQueryResult() {
        return new QueryResult();
    }

    /**
     * Create an instance of {@link Result }
     * 
     */
    public Result createResult() {
        return new Result();
    }

    /**
     * Create an instance of {@link QueryPersonSocResult }
     * 
     */
    public QueryPersonSocResult createQueryPersonSocResult() {
        return new QueryPersonSocResult();
    }

    /**
     * Create an instance of {@link LoginResult }
     * 
     */
    public LoginResult createLoginResult() {
        return new LoginResult();
    }

    /**
     * Create an instance of {@link ApplyDataForm }
     * 
     */
    public ApplyDataForm createApplyDataForm() {
        return new ApplyDataForm();
    }

    /**
     * Create an instance of {@link FormBean }
     * 
     */
    public FormBean createFormBean() {
        return new FormBean();
    }

    /**
     * Create an instance of {@link AddResult }
     * 
     */
    public AddResult createAddResult() {
        return new AddResult();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddNewCase }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.mohw.gov.tw/socs/", name = "AddNewCase")
    public JAXBElement<AddNewCase> createAddNewCase(AddNewCase value) {
        return new JAXBElement<AddNewCase>(_AddNewCase_QNAME, AddNewCase.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddNewCaseResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.mohw.gov.tw/socs/", name = "AddNewCaseResponse")
    public JAXBElement<AddNewCaseResponse> createAddNewCaseResponse(AddNewCaseResponse value) {
        return new JAXBElement<AddNewCaseResponse>(_AddNewCaseResponse_QNAME, AddNewCaseResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LoginVerification }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.mohw.gov.tw/socs/", name = "LoginVerification")
    public JAXBElement<LoginVerification> createLoginVerification(LoginVerification value) {
        return new JAXBElement<LoginVerification>(_LoginVerification_QNAME, LoginVerification.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LoginVerificationResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.mohw.gov.tw/socs/", name = "LoginVerificationResponse")
    public JAXBElement<LoginVerificationResponse> createLoginVerificationResponse(LoginVerificationResponse value) {
        return new JAXBElement<LoginVerificationResponse>(_LoginVerificationResponse_QNAME, LoginVerificationResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link QueryAppNoStatus }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.mohw.gov.tw/socs/", name = "QueryAppNoStatus")
    public JAXBElement<QueryAppNoStatus> createQueryAppNoStatus(QueryAppNoStatus value) {
        return new JAXBElement<QueryAppNoStatus>(_QueryAppNoStatus_QNAME, QueryAppNoStatus.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link QueryAppNoStatusResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.mohw.gov.tw/socs/", name = "QueryAppNoStatusResponse")
    public JAXBElement<QueryAppNoStatusResponse> createQueryAppNoStatusResponse(QueryAppNoStatusResponse value) {
        return new JAXBElement<QueryAppNoStatusResponse>(_QueryAppNoStatusResponse_QNAME, QueryAppNoStatusResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link QueryPersonSoc }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.mohw.gov.tw/socs/", name = "QueryPersonSoc")
    public JAXBElement<QueryPersonSoc> createQueryPersonSoc(QueryPersonSoc value) {
        return new JAXBElement<QueryPersonSoc>(_QueryPersonSoc_QNAME, QueryPersonSoc.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link QueryPersonSocResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.mohw.gov.tw/socs/", name = "QueryPersonSocResponse")
    public JAXBElement<QueryPersonSocResponse> createQueryPersonSocResponse(QueryPersonSocResponse value) {
        return new JAXBElement<QueryPersonSocResponse>(_QueryPersonSocResponse_QNAME, QueryPersonSocResponse.class, null, value);
    }

}
