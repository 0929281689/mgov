package com.tist.service;

import com.tist.domain.AppHelp;

/**
 * 自己的流程自己判斷
 * 
 * @author Franky
 *
 */
public interface AppHelpProcessService {

    AppHelp checkAndAssign(AppHelp appHelp);

}
