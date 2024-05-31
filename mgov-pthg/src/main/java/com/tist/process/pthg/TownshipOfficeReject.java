package com.tist.process.pthg;

import org.springframework.stereotype.Component;

import com.tist.domain.AppHelpStatus;
import com.tist.process.ProcessMonitor;
import com.tist.security.SecurityContext;

/**
 * 審查狀態是公所初審退件時應處理事項
 * 
 * @author Franky
 *
 */
@Component("com.tist.process.pthg.TownshipOfficeReject")
public class TownshipOfficeReject implements ProcessMonitor {

    @Override
    public void onCheck(com.tist.domain.AppHelp appHelp) {
        if (appHelp.getStatus() != AppHelpStatus.公所退件) {
            return;
        }
        appHelp.setMiddleOfficer(SecurityContext.getUser());
    }

}
