package com.tist.net.ssl;

import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

import javax.net.ssl.X509TrustManager;

/**
 * 一律通過
 * 
 * @author Franky
 */
public class AllPassTrustManager implements X509TrustManager {

    @Override
    public void checkClientTrusted(X509Certificate[] certs, String authType)
        throws CertificateException {

    }

    @Override
    public void checkServerTrusted(X509Certificate[] certs, String authType)
        throws CertificateException {

    }

    @Override
    public X509Certificate[] getAcceptedIssuers() {
        return null;
    }

}
