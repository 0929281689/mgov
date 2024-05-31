package com.tist.web.api;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.AppRalipd;
import com.tist.service.AppRalipdService;

/**
 * 低收入戶身障者租屋補助
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.AppRalipdController")
@RequestMapping("/api/app-ralipd")
public class AppRalipdController
    extends AbstractAppController<AppRalipdService, AppRalipd> {

    @Resource
    private AppRalipdService appRalipdService;

    @PostConstruct
    public void init() {
        setService(appRalipdService);
    }
}
