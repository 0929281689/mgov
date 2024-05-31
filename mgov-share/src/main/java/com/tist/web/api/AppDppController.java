package com.tist.web.api;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.AppDpp;
import com.tist.service.AppDppService;

/**
 * 身心障礙停車證
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.AppDppController")
@RequestMapping("/api/app-dpp")
public class AppDppController extends AbstractAppController<AppDppService, AppDpp> {

    @Resource
    private AppDppService appDppService;

    @PostConstruct
    public void init() {
        setService(appDppService);
    }
}
