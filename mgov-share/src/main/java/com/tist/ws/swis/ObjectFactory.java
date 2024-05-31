
package com.tist.ws.swis;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tist.ws.swis package. 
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

    private final static QName _AddAppSwis_QNAME = new QName("http://swis.sfaa.gov.tw/services", "addAppSwis");
    private final static QName _AddAppSwisResponse_QNAME = new QName("http://swis.sfaa.gov.tw/services", "addAppSwisResponse");
    private final static QName _AddAppUnemployParenting_QNAME = new QName("http://swis.sfaa.gov.tw/services", "addAppUnemployParenting");
    private final static QName _AddAppUnemployParentingResponse_QNAME = new QName("http://swis.sfaa.gov.tw/services", "addAppUnemployParentingResponse");
    private final static QName _GetAppSwisStatusByNo_QNAME = new QName("http://swis.sfaa.gov.tw/services", "getAppSwisStatusByNo");
    private final static QName _GetAppSwisStatusByNoResponse_QNAME = new QName("http://swis.sfaa.gov.tw/services", "getAppSwisStatusByNoResponse");
    private final static QName _GetAppUnemployParentingStatusByNo_QNAME = new QName("http://swis.sfaa.gov.tw/services", "getAppUnemployParentingStatusByNo");
    private final static QName _GetAppUnemployParentingStatusByNoResponse_QNAME = new QName("http://swis.sfaa.gov.tw/services", "getAppUnemployParentingStatusByNoResponse");
    private final static QName _Login_QNAME = new QName("http://swis.sfaa.gov.tw/services", "login");
    private final static QName _LoginResponse_QNAME = new QName("http://swis.sfaa.gov.tw/services", "loginResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tist.ws.swis
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AddAppSwis }
     * 
     */
    public AddAppSwis createAddAppSwis() {
        return new AddAppSwis();
    }

    /**
     * Create an instance of {@link AddAppSwisResponse }
     * 
     */
    public AddAppSwisResponse createAddAppSwisResponse() {
        return new AddAppSwisResponse();
    }

    /**
     * Create an instance of {@link AddAppUnemployParenting }
     * 
     */
    public AddAppUnemployParenting createAddAppUnemployParenting() {
        return new AddAppUnemployParenting();
    }

    /**
     * Create an instance of {@link AddAppUnemployParentingResponse }
     * 
     */
    public AddAppUnemployParentingResponse createAddAppUnemployParentingResponse() {
        return new AddAppUnemployParentingResponse();
    }

    /**
     * Create an instance of {@link GetAppSwisStatusByNo }
     * 
     */
    public GetAppSwisStatusByNo createGetAppSwisStatusByNo() {
        return new GetAppSwisStatusByNo();
    }

    /**
     * Create an instance of {@link GetAppSwisStatusByNoResponse }
     * 
     */
    public GetAppSwisStatusByNoResponse createGetAppSwisStatusByNoResponse() {
        return new GetAppSwisStatusByNoResponse();
    }

    /**
     * Create an instance of {@link GetAppUnemployParentingStatusByNo }
     * 
     */
    public GetAppUnemployParentingStatusByNo createGetAppUnemployParentingStatusByNo() {
        return new GetAppUnemployParentingStatusByNo();
    }

    /**
     * Create an instance of {@link GetAppUnemployParentingStatusByNoResponse }
     * 
     */
    public GetAppUnemployParentingStatusByNoResponse createGetAppUnemployParentingStatusByNoResponse() {
        return new GetAppUnemployParentingStatusByNoResponse();
    }

    /**
     * Create an instance of {@link Login }
     * 
     */
    public Login createLogin() {
        return new Login();
    }

    /**
     * Create an instance of {@link LoginResponse }
     * 
     */
    public LoginResponse createLoginResponse() {
        return new LoginResponse();
    }

    /**
     * Create an instance of {@link LoginResult }
     * 
     */
    public LoginResult createLoginResult() {
        return new LoginResult();
    }

    /**
     * Create an instance of {@link Result }
     * 
     */
    public Result createResult() {
        return new Result();
    }

    /**
     * Create an instance of {@link StatusResult }
     * 
     */
    public StatusResult createStatusResult() {
        return new StatusResult();
    }

    /**
     * Create an instance of {@link AppSwis }
     * 
     */
    public AppSwis createAppSwis() {
        return new AppSwis();
    }

    /**
     * Create an instance of {@link AppHelpPerson }
     * 
     */
    public AppHelpPerson createAppHelpPerson() {
        return new AppHelpPerson();
    }

    /**
     * Create an instance of {@link AppResult }
     * 
     */
    public AppResult createAppResult() {
        return new AppResult();
    }

    /**
     * Create an instance of {@link SwisResult }
     * 
     */
    public SwisResult createSwisResult() {
        return new SwisResult();
    }

    /**
     * Create an instance of {@link SwisStatus }
     * 
     */
    public SwisStatus createSwisStatus() {
        return new SwisStatus();
    }

    /**
     * Create an instance of {@link AppUnemployParenting }
     * 
     */
    public AppUnemployParenting createAppUnemployParenting() {
        return new AppUnemployParenting();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddAppSwis }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "addAppSwis")
    public JAXBElement<AddAppSwis> createAddAppSwis(AddAppSwis value) {
        return new JAXBElement<AddAppSwis>(_AddAppSwis_QNAME, AddAppSwis.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddAppSwisResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "addAppSwisResponse")
    public JAXBElement<AddAppSwisResponse> createAddAppSwisResponse(AddAppSwisResponse value) {
        return new JAXBElement<AddAppSwisResponse>(_AddAppSwisResponse_QNAME, AddAppSwisResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddAppUnemployParenting }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "addAppUnemployParenting")
    public JAXBElement<AddAppUnemployParenting> createAddAppUnemployParenting(AddAppUnemployParenting value) {
        return new JAXBElement<AddAppUnemployParenting>(_AddAppUnemployParenting_QNAME, AddAppUnemployParenting.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddAppUnemployParentingResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "addAppUnemployParentingResponse")
    public JAXBElement<AddAppUnemployParentingResponse> createAddAppUnemployParentingResponse(AddAppUnemployParentingResponse value) {
        return new JAXBElement<AddAppUnemployParentingResponse>(_AddAppUnemployParentingResponse_QNAME, AddAppUnemployParentingResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAppSwisStatusByNo }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "getAppSwisStatusByNo")
    public JAXBElement<GetAppSwisStatusByNo> createGetAppSwisStatusByNo(GetAppSwisStatusByNo value) {
        return new JAXBElement<GetAppSwisStatusByNo>(_GetAppSwisStatusByNo_QNAME, GetAppSwisStatusByNo.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAppSwisStatusByNoResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "getAppSwisStatusByNoResponse")
    public JAXBElement<GetAppSwisStatusByNoResponse> createGetAppSwisStatusByNoResponse(GetAppSwisStatusByNoResponse value) {
        return new JAXBElement<GetAppSwisStatusByNoResponse>(_GetAppSwisStatusByNoResponse_QNAME, GetAppSwisStatusByNoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAppUnemployParentingStatusByNo }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "getAppUnemployParentingStatusByNo")
    public JAXBElement<GetAppUnemployParentingStatusByNo> createGetAppUnemployParentingStatusByNo(GetAppUnemployParentingStatusByNo value) {
        return new JAXBElement<GetAppUnemployParentingStatusByNo>(_GetAppUnemployParentingStatusByNo_QNAME, GetAppUnemployParentingStatusByNo.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAppUnemployParentingStatusByNoResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "getAppUnemployParentingStatusByNoResponse")
    public JAXBElement<GetAppUnemployParentingStatusByNoResponse> createGetAppUnemployParentingStatusByNoResponse(GetAppUnemployParentingStatusByNoResponse value) {
        return new JAXBElement<GetAppUnemployParentingStatusByNoResponse>(_GetAppUnemployParentingStatusByNoResponse_QNAME, GetAppUnemployParentingStatusByNoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Login }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "login")
    public JAXBElement<Login> createLogin(Login value) {
        return new JAXBElement<Login>(_Login_QNAME, Login.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LoginResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://swis.sfaa.gov.tw/services", name = "loginResponse")
    public JAXBElement<LoginResponse> createLoginResponse(LoginResponse value) {
        return new JAXBElement<LoginResponse>(_LoginResponse_QNAME, LoginResponse.class, null, value);
    }

}
