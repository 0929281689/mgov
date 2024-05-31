package com.tist.process.pthg;

import org.springframework.stereotype.Component;

import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.process.ProcessMonitor;
import com.tist.security.SecurityContext;

/**
 * 審查狀態是縣府複審審查中時應處理事項
 * 
 * @author Franky
 *
 */
@Component("com.tist.process.pthg.SendToCountyOffice")
public class SendToCountyOffice implements ProcessMonitor {

    @Override
    public void onCheck(AppHelp appHelp) {
        if (appHelp.getStatus() != AppHelpStatus.縣府複審中) {
            return;
        }
        appHelp.setMiddleOfficer(SecurityContext.getUser());
    }

}
