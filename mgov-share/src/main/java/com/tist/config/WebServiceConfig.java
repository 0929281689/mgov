package com.tist.config;

import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.jaxws.JaxWsProxyFactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import com.tist.bean.ws.ServiceSetting;
import com.tist.util.SoapUtils;
import com.tist.ws.icf.IcfService;
import com.tist.ws.nap.NapService;
import com.tist.ws.socs.SocsLocalWebService;
import com.tist.ws.swis.SwisService;

/**
 * Web Service 設定
 * 
 * @author Franky
 */
@Configuration
public class WebServiceConfig {

    @Autowired
    private Setting setting;

    /**
     * e關懷 jax-ws client
     * 
     * @return
     */
    @Bean
    public SocsLocalWebService socsLocalWebService() {
        JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(SocsLocalWebService.class);
        factory.setAddress(setting.getSocs().getAddress());
        SocsLocalWebService service = (SocsLocalWebService) factory.create();
        SoapUtils.disableTlsServerCertificateCheck(ClientProxy.getClient(service));
        return service;
    }

    /**
     * 國民年金 jax-ws client
     * 
     * @return
     */
    @Bean
    public NapService napService() {
        JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(NapService.class);
        factory.setAddress(setting.getNap().getAddress());
        NapService service = (NapService) factory.create();
        SoapUtils.disableTlsServerCertificateCheck(ClientProxy.getClient(service));
        return service;
    }

    /**
     * 特境 jax-ws client
     * 
     * @return
     */
    @Bean
    public SwisService swisService() {
        JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(SwisService.class);
        factory.setAddress(setting.getNap().getAddress());
        SwisService service = (SwisService) factory.create();
        SoapUtils.disableTlsServerCertificateCheck(ClientProxy.getClient(service));
        return service;
    }

    /**
     * 身障 jax-ws client
     * 
     * @return
     */
    @Bean
    public IcfService icfService() {
        JaxWsProxyFactoryBean factory = new JaxWsProxyFactoryBean();
        factory.setServiceClass(IcfService.class);
        factory.setAddress(setting.getIcf().getAddress());
        IcfService service = (IcfService) factory.create();
        SoapUtils.disableTlsServerCertificateCheck(ClientProxy.getClient(service));
        return service;
    }

    @Component
    @ConfigurationProperties(prefix = "tist.ws")
    public static class Setting {
        /** e關懷 */
        private ServiceSetting socs;

        /** 特境 */
        private ServiceSetting swis;

        /** 國民年金 */
        private ServiceSetting nap;

        /** 身障 */
        private ServiceSetting icf;

        public ServiceSetting getSocs() {
            return socs;
        }

        public void setSocs(ServiceSetting socs) {
            this.socs = socs;
        }

        public ServiceSetting getSwis() {
            return swis;
        }

        public void setSwis(ServiceSetting swis) {
            this.swis = swis;
        }

        public ServiceSetting getNap() {
            return nap;
        }

        public void setNap(ServiceSetting nap) {
            this.nap = nap;
        }

        public ServiceSetting getIcf() {
            return icf;
        }

        public void setIcf(ServiceSetting icf) {
            this.icf = icf;
        }
    }

}
