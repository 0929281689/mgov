package com.tist.util;

import javax.net.ssl.TrustManager;

import org.apache.cxf.configuration.jsse.TLSClientParameters;
import org.apache.cxf.endpoint.Client;
import org.apache.cxf.transport.http.HTTPConduit;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tist.net.ssl.AllPassTrustManager;

public class SoapUtils {

    private static final Logger LOGGER = LoggerFactory.getLogger(SoapUtils.class);

    private SoapUtils() {
    }

    public static void disableTlsServerCertificateCheck(Client client) {

        if (!(client.getConduit() instanceof HTTPConduit)) {
            LOGGER.warn(
                "Conduit not of type HTTPConduit ("
                    + client.getConduit().getClass().getName()
                    + ") , skip disabling server certification validation.");
            return;
        }

        LOGGER.warn(
            "Disables server certification validation for: "
                + client.getEndpoint().getEndpointInfo().getAddress());

        HTTPConduit httpConduit = (HTTPConduit) client.getConduit();
        TLSClientParameters tlsParams = new TLSClientParameters();
        TrustManager[] trustAllCerts = new TrustManager[] { new AllPassTrustManager() };
        tlsParams.setTrustManagers(trustAllCerts);
        tlsParams.setDisableCNCheck(true);
        httpConduit.setTlsClientParameters(tlsParams);
    }
}
