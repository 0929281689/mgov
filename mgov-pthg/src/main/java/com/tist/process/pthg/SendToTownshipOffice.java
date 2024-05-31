package com.tist.process.pthg;

import org.springframework.stereotype.Component;

import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.process.ProcessMonitor;
import com.tist.security.SecurityContext;

/**
 * 審查狀態是公所初審中時應處理事項
 * 
 * @author Franky
 * 
 */
@Component("com.tist.process.pthg.SendToTownshipOffice")
public class SendToTownshipOffice implements ProcessMonitor {

    @Override
    public void onCheck(AppHelp appHelp) {
        if (appHelp.getStatus() != AppHelpStatus.公所初審中) {
            return;
        }
        appHelp.setFirstOfficer(SecurityContext.getUser());
        appHelp.setCaseIsRun(true);
    }

}
