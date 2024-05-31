package com.tist.web.api;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.AppImcs;
import com.tist.service.AppImcsService;

/**
 * 傷病醫療看護費補助
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.AppImcsController")
@RequestMapping("/api/app-imcs")
public class AppImcsController extends AbstractAppController<AppImcsService, AppImcs> {

    @Resource
    private AppImcsService appImcsService;

    @PostConstruct
    public void init() {
        setService(appImcsService);
    }
}
