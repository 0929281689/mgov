package com.tist.process.pthg;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppUnemployParenting;
import com.tist.process.ProcessMonitor;
import com.tist.service.AppUnemployParentingService;

/**
 * 拋轉父母未就業育兒津貼申請到特境系統
 * 
 * @author Franky
 */
@Component("com.tist.process.pthg.TownshipSendUnemployParenting")
public class TownshipSendUnemployParenting implements ProcessMonitor {

    @Resource
    private AppUnemployParentingService appUnemployParentingService;

    @Override
    public void onCheck(AppHelp appHelp) {
        if (appHelp.getStatus() != AppHelpStatus.拋轉) {
            return;
        }
        if (!(appHelp instanceof AppUnemployParenting)) {
            return;
        }

        // 有拋轉過不重複拋轉
        if (!StringUtils.isEmpty(appHelp.getCentralGovCaseNo())) {
            throw new RuntimeException("重複拋轉");
        }

        // TODO 尚未移植父母未就業介接web service
    }

}
