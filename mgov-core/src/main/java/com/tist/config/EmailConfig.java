package com.tist.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * Email設定，使用的套件也是透過spring boot寫成，只要指定要掃描的package即可
 * 
 * @author Franky
 *
 */
@Configuration
@ComponentScan(
    basePackages = {
        "it.ozimov.springboot.mail",
        "it.ozimov.springboot.templating.mail.service",
        "it.ozimov.springboot.templating.mail.utils" })
public class EmailConfig {

}
