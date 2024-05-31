package com.tist.process.pthg;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import com.tist.domain.AppHelpStatus;
import com.tist.process.ProcessMonitor;
import com.tist.security.SecurityContext;

/**
 * 審查狀態是公所初審結案時應處理事項
 * 
 * @author Franky
 * 
 */
@Component("com.tist.process.pthg.TownshipOfficeAgree")
public class TownshipOfficeAgree implements ProcessMonitor {

    @Override
    public void onCheck(com.tist.domain.AppHelp appHelp) {
        if (appHelp.getStatus() != AppHelpStatus.公所初審結案) {
            return;
        }
        appHelp.setMiddleOfficer(SecurityContext.getUser());
        appHelp.setDistrictCloseDate(LocalDate.now());
        appHelp.setCaseIsRun(false);
    }

}
