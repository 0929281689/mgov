package com.tist.config;

import com.tist.freemarker.AppObjectWrapper;
import com.tist.util.DateUtils;

import fr.opensagres.xdocreport.document.discovery.ITemplateEngineInitializerDiscovery;
import fr.opensagres.xdocreport.template.ITemplateEngine;
import fr.opensagres.xdocreport.template.TemplateEngineKind;
import fr.opensagres.xdocreport.template.freemarker.FreemarkerTemplateEngine;
import freemarker.template.Configuration;

/**
 * 這不是Spring
 * Bean，註冊於resources/META-INF/services/fr.opensagres.xdocreport.document.discovery.ITemplateEngineInitializerDiscovery
 * 
 * @author Franky
 * @see https://github.com/opensagres/xdocreport/wiki/FreemarkerTemplate
 *
 */
public class XdocReportFreemarkerConfig implements ITemplateEngineInitializerDiscovery {

    @Override
    public String getDescription() {
        return null;
    }

    @Override
    public String getId() {
        return XdocReportFreemarkerConfig.class.getName();
    }

    @Override
    public String getDocumentKind() {
        return null;
    }

    @Override
    public void initialize(ITemplateEngine templateEngine) {
        if (TemplateEngineKind.Freemarker.name().equals(templateEngine.getKind())) {
            Configuration config = ((FreemarkerTemplateEngine) templateEngine)
                .getFreemarkerConfiguration();
            config.setObjectWrapper(
                new AppObjectWrapper(config.getIncompatibleImprovements(),
                    DateUtils.EEEMMDD_SAY, DateUtils.EEEMMDD_KKMM_SAY));
        }
    }

}
