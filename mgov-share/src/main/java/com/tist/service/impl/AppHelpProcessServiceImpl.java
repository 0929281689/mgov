package com.tist.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.tist.domain.AppHelp;
import com.tist.process.ProcessMonitor;
import com.tist.service.AppHelpProcessService;

@Service("com.tist.service.impl.AppHelpProcessServiceImpl")
public class AppHelpProcessServiceImpl implements AppHelpProcessService {

    @Resource
    private List<ProcessMonitor> processMonitors;

    @Override
    public AppHelp checkAndAssign(AppHelp appHelp) {
        for (ProcessMonitor processMonitor : processMonitors) {
            processMonitor.onCheck(appHelp);
        }
        return appHelp;
    }

}
