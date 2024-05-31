
package com.tist.ws.nap;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.tist.ws.nap package. 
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

    private final static QName _AddAppNap_QNAME = new QName("http://nap.mohw.gov.tw/services", "addAppNap");
    private final static QName _AddAppNapResponse_QNAME = new QName("http://nap.mohw.gov.tw/services", "addAppNapResponse");
    private final static QName _GetAppNapStatusByNo_QNAME = new QName("http://nap.mohw.gov.tw/services", "getAppNapStatusByNo");
    private final static QName _GetAppNapStatusByNoResponse_QNAME = new QName("http://nap.mohw.gov.tw/services", "getAppNapStatusByNoResponse");
    private final static QName _GetAppNapStatusByNos_QNAME = new QName("http://nap.mohw.gov.tw/services", "getAppNapStatusByNos");
    private final static QName _GetAppNapStatusByNosResponse_QNAME = new QName("http://nap.mohw.gov.tw/services", "getAppNapStatusByNosResponse");
    private final static QName _Login_QNAME = new QName("http://nap.mohw.gov.tw/services", "login");
    private final static QName _LoginResponse_QNAME = new QName("http://nap.mohw.gov.tw/services", "loginResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.tist.ws.nap
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link AddAppNap }
     * 
     */
    public AddAppNap createAddAppNap() {
        return new AddAppNap();
    }

    /**
     * Create an instance of {@link AddAppNapResponse }
     * 
     */
    public AddAppNapResponse createAddAppNapResponse() {
        return new AddAppNapResponse();
    }

    /**
     * Create an instance of {@link GetAppNapStatusByNo }
     * 
     */
    public GetAppNapStatusByNo createGetAppNapStatusByNo() {
        return new GetAppNapStatusByNo();
    }

    /**
     * Create an instance of {@link GetAppNapStatusByNoResponse }
     * 
     */
    public GetAppNapStatusByNoResponse createGetAppNapStatusByNoResponse() {
        return new GetAppNapStatusByNoResponse();
    }

    /**
     * Create an instance of {@link GetAppNapStatusByNos }
     * 
     */
    public GetAppNapStatusByNos createGetAppNapStatusByNos() {
        return new GetAppNapStatusByNos();
    }

    /**
     * Create an instance of {@link GetAppNapStatusByNosResponse }
     * 
     */
    public GetAppNapStatusByNosResponse createGetAppNapStatusByNosResponse() {
        return new GetAppNapStatusByNosResponse();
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
     * Create an instance of {@link AppNap }
     * 
     */
    public AppNap createAppNap() {
        return new AppNap();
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
     * Create an instance of {@link JAXBElement }{@code <}{@link AddAppNap }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://nap.mohw.gov.tw/services", name = "addAppNap")
    public JAXBElement<AddAppNap> createAddAppNap(AddAppNap value) {
        return new JAXBElement<AddAppNap>(_AddAppNap_QNAME, AddAppNap.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link AddAppNapResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://nap.mohw.gov.tw/services", name = "addAppNapResponse")
    public JAXBElement<AddAppNapResponse> createAddAppNapResponse(AddAppNapResponse value) {
        return new JAXBElement<AddAppNapResponse>(_AddAppNapResponse_QNAME, AddAppNapResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAppNapStatusByNo }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://nap.mohw.gov.tw/services", name = "getAppNapStatusByNo")
    public JAXBElement<GetAppNapStatusByNo> createGetAppNapStatusByNo(GetAppNapStatusByNo value) {
        return new JAXBElement<GetAppNapStatusByNo>(_GetAppNapStatusByNo_QNAME, GetAppNapStatusByNo.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAppNapStatusByNoResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://nap.mohw.gov.tw/services", name = "getAppNapStatusByNoResponse")
    public JAXBElement<GetAppNapStatusByNoResponse> createGetAppNapStatusByNoResponse(GetAppNapStatusByNoResponse value) {
        return new JAXBElement<GetAppNapStatusByNoResponse>(_GetAppNapStatusByNoResponse_QNAME, GetAppNapStatusByNoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAppNapStatusByNos }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://nap.mohw.gov.tw/services", name = "getAppNapStatusByNos")
    public JAXBElement<GetAppNapStatusByNos> createGetAppNapStatusByNos(GetAppNapStatusByNos value) {
        return new JAXBElement<GetAppNapStatusByNos>(_GetAppNapStatusByNos_QNAME, GetAppNapStatusByNos.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GetAppNapStatusByNosResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://nap.mohw.gov.tw/services", name = "getAppNapStatusByNosResponse")
    public JAXBElement<GetAppNapStatusByNosResponse> createGetAppNapStatusByNosResponse(GetAppNapStatusByNosResponse value) {
        return new JAXBElement<GetAppNapStatusByNosResponse>(_GetAppNapStatusByNosResponse_QNAME, GetAppNapStatusByNosResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link Login }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://nap.mohw.gov.tw/services", name = "login")
    public JAXBElement<Login> createLogin(Login value) {
        return new JAXBElement<Login>(_Login_QNAME, Login.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link LoginResponse }{@code >}}
     * 
     */
    @XmlElementDecl(namespace = "http://nap.mohw.gov.tw/services", name = "loginResponse")
    public JAXBElement<LoginResponse> createLoginResponse(LoginResponse value) {
        return new JAXBElement<LoginResponse>(_LoginResponse_QNAME, LoginResponse.class, null, value);
    }

}
