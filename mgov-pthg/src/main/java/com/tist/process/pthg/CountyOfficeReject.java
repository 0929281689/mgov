package com.tist.process.pthg;

import org.springframework.stereotype.Component;

import com.tist.domain.AppHelpStatus;
import com.tist.process.ProcessMonitor;
import com.tist.security.SecurityContext;

/**
 * 審查狀態是縣府複審退件時應處理事項
 * 
 * @author Franky
 * 
 */
@Component("com.tist.process.pthg.CountyOfficeReject")
public class CountyOfficeReject implements ProcessMonitor {

    @Override
    public void onCheck(com.tist.domain.AppHelp appHelp) {
        if (appHelp.getStatus() != AppHelpStatus.縣府退件) {
            return;
        }
        appHelp.setTopOfficer(SecurityContext.getUser());
    }

}
