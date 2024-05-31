package com.tist.web.api;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.AppDcc;
import com.tist.service.AppDccService;

/**
 * 身心障礙日間照顧及住宿式照顧費用補助
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.AppDccController")
@RequestMapping("/api/app-dcc")
public class AppDccController extends AbstractAppController<AppDccService, AppDcc> {

    @Resource
    private AppDccService appDccService;

    @PostConstruct
    public void init() {
        setService(appDccService);
    }

}
