package com.tist.web.admin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.bean.HelperCriteriaVO;
import com.tist.bean.HelperWelfareVO;
import com.tist.domain.HelperConfig;
import com.tist.domain.HelperWelfare;
import com.tist.helper.service.HelperService;

@RestController("com.tist.web.admin.HelperController")
@RequestMapping("/helper")
public class HelperController {

    @Autowired
    private HelperService service;

    @GetMapping("/config/list")
    public List<HelperConfig> getConfigList() {
        return service.getConfigs();
    }

    @GetMapping("/welfare/list")
    public List<HelperWelfare> getActiveWelfareList() {
        return service.getActiveWelfares();
    }

    @PostMapping(value = "/recomend")
    public List<HelperWelfareVO> getRecomendation(
        @RequestBody HelperCriteriaVO criteria) {
        return service.getRecomendation(criteria);
    }

}
