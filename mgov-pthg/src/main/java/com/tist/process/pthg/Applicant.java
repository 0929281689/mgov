package com.tist.process.pthg;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.process.ProcessMonitor;
import com.tist.service.AppHelpService;

/**
 * 審查狀態是申請時應處理事項
 * 
 * @author Franky
 * 
 */
@Component("com.tist.process.pthg.Applicant")
public class Applicant implements ProcessMonitor {

    @Resource
    private AppHelpService appHelpService;

    @Override
    public void onCheck(AppHelp appHelp) {
        if (StringUtils.isEmpty(appHelp.getId()) && StringUtils.isEmpty(appHelp.getAppNo())) {
            appHelp.setStatus(AppHelpStatus.申請);
            appHelp.setAppNo(appHelpService.getNextAppNoByType(appHelp.getAppType()));
        }
    }

}
