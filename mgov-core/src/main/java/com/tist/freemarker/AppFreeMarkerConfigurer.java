package com.tist.freemarker;

import java.io.IOException;
import java.util.Properties;

import javax.annotation.PostConstruct;
import javax.inject.Inject;

import org.springframework.boot.autoconfigure.freemarker.FreeMarkerProperties;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.view.freemarker.FreeMarkerConfigurer;

import com.tist.util.DateUtils;

import freemarker.template.Configuration;
import freemarker.template.TemplateException;

/**
 * 
 * @author Franky
 * @see https://github.com/brightinteractive/spring-boot-webapp-starter
 */
@Component
public class AppFreeMarkerConfigurer extends FreeMarkerConfigurer {

    @Inject
    private FreeMarkerProperties properties;

    @PostConstruct
    public void applyProperties() {
        setTemplateLoaderPaths(this.properties.getTemplateLoaderPath());
        setDefaultEncoding(this.properties.getCharsetName());
        Properties settings = new Properties();
        settings.putAll(this.properties.getSettings());
        setFreemarkerSettings(settings);
        setPreferFileSystemAccess(false);
    }

    @Override
    protected void postProcessConfiguration(Configuration config)
        throws IOException, TemplateException {
        config.setObjectWrapper(
            new AppObjectWrapper(config.getIncompatibleImprovements(),
                DateUtils.EEEMMDD_LONG, DateUtils.EEEMMDDKKMM_LONG));
    }
}
