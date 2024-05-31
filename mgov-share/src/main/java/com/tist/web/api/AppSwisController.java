package com.tist.web.api;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.AppSwis;
import com.tist.service.AppSwisService;

/**
 * 特境家庭生活扶助、弱勢兒童及少年生活扶持、弱勢家庭兒童及少年緊急生活
 * 
 * @author Tim
 *
 */
@RestController("com.tist.web.api.AppSwisController")
@RequestMapping("/api/app-swis")
public class AppSwisController extends AbstractAppController<AppSwisService, AppSwis> {

    @Resource
    private AppSwisService appSwisService;

    @PostConstruct
    public void init() {
        setService(appSwisService);
    }
}