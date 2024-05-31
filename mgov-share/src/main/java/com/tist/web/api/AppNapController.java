package com.tist.web.api;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.AppNap;
import com.tist.service.AppNapService;

/**
 * 國民年金所得未達一定標準保費減免
 * 
 * @author Tim
 *
 */
@RestController("com.tist.web.api.AppNapController")
@RequestMapping(value = "/api/app-nap")
public class AppNapController extends AbstractAppController<AppNapService, AppNap> {

    @Resource
    private AppNapService appNapService;

    @PostConstruct
    public void init() {
        setService(appNapService);
    }
}
