package com.tist.process.pthg;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppNap;
import com.tist.process.ProcessMonitor;

/**
 * 拋國民年金保費減免申請到國民年金系統
 * 
 * @author Franky
 */
@Component("com.tist.process.pthg.TownshipSendNap")
public class TownshipSendNap implements ProcessMonitor {

    @Override
    public void onCheck(AppHelp appHelp) {
        if (appHelp.getStatus() != AppHelpStatus.拋轉) {
            return;
        }
        if (!(appHelp instanceof AppNap)) {
            return;
        }
        // 有拋轉過不重複拋轉
        if (!StringUtils.isEmpty(appHelp.getCentralGovCaseNo())) {
            throw new RuntimeException("重複拋轉");
        }

    }

}
