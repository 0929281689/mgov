package com.tist.service.impl;

import javax.annotation.Resource;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.tist.config.SyncWelfareConfig;
import com.tist.service.CountryCodeService;
import com.tist.service.SyncWelfareRobotService;
import com.tist.service.SyncWelfareService;
import com.tist.util.SpringUtils;

@Service("com.tist.service.impl.SyncWelfareRobotServiceImpl")
public class SyncWelfareRobotServiceImpl implements SyncWelfareRobotService {

    @Resource
    private SyncWelfareConfig config;

    @Resource
    private CountryCodeService countryCodeService;

    @Scheduled(cron = "0 0 4 * * ?")
    @Override
    public void execute() {
        countryCodeService.initCache();
        config.getConfigs().forEach(cfg -> {
            SyncWelfareService service = (SyncWelfareService) SpringUtils
                .getBean(cfg.getService());
            service.execute(cfg.getSftp());
        });
        countryCodeService.clearCache();
    }

}
