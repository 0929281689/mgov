package com.tist.web.api;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.AppUnemployParenting;
import com.tist.service.AppUnemployParentingService;

/**
 * 父母未就業育兒津貼
 * 
 * @author Tim
 *
 */
@RestController("com.tist.web.api.AppUnemployParentingController")
@RequestMapping("/api/app-unemploy-parenting")
public class AppUnemployParentingController
    extends AbstractAppController<AppUnemployParentingService, AppUnemployParenting> {

    @Resource
    private AppUnemployParentingService appUnemployParentingService;

    @PostConstruct
    public void init() {
        setService(appUnemployParentingService);
    }
}
