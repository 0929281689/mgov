package com.tist.service;

import com.tist.ws.icf.NoticeFilter;

/**
 * 同步中央的身障換證通知清冊
 * 
 * @author Franky
 */
public interface SyncAppDmNoticeService {

    void execute();

    void syncByFilter(NoticeFilter filter);
}
