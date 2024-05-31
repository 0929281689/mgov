package com.tist.web.api;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.AppOpsca;
import com.tist.service.AppOpscaService;

/**
 * 中低老人特別照顧津貼
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.AppOpscaController")
@RequestMapping("/api/app-opsca")
public class AppOpscaController extends AbstractAppController<AppOpscaService, AppOpsca> {

    @Resource
    private AppOpscaService appOpscaService;

    @PostConstruct
    public void init() {
        setService(appOpscaService);
    }
}
