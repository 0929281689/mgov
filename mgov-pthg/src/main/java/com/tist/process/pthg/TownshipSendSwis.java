package com.tist.process.pthg;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppSwis;
import com.tist.process.ProcessMonitor;

/**
 * 拋轉特境家庭暨兒少扶助申請到特境系統
 * 
 * @author Franky
 */
@Component("com.tist.process.pthg.TownshipSendSwis")
public class TownshipSendSwis implements ProcessMonitor {

    @Override
    public void onCheck(AppHelp appHelp) {
        if (appHelp.getStatus() != AppHelpStatus.拋轉) {
            return;
        }

        if (!(appHelp instanceof AppSwis)) {
            return;
        }

        // 有拋轉過不重複拋轉
        if (!StringUtils.isEmpty(appHelp.getCentralGovCaseNo())) {
            throw new RuntimeException("重複拋轉");
        }

    }

}
