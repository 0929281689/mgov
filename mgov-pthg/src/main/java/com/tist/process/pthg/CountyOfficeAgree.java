package com.tist.process.pthg;

import org.springframework.stereotype.Component;

import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.process.ProcessMonitor;
import com.tist.security.SecurityContext;

/**
 * 審查狀態是縣府複審結案時應處理事項
 * 
 * @author Franky
 *
 */
@Component("com.tist.process.pthg.CountyOfficeAgree")
public class CountyOfficeAgree implements ProcessMonitor {

    @Override
    public void onCheck(AppHelp appHelp) {
        if (appHelp.getStatus() != AppHelpStatus.縣府複審結案) {
            return;
        }
        appHelp.setTopOfficer(SecurityContext.getUser());
    }

}
