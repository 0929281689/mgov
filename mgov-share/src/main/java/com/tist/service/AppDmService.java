package com.tist.service;

import java.util.List;
import java.util.Map;

import com.tist.domain.AppDm;
import com.tist.domain.AppDmNotice;

public interface AppDmService extends LazyProcessService<AppDm> {

    /**
     * 取得細項法定福利服務項目
     * 
     * @param no
     * @return
     */
    Map<String, Map<String, String>> findSubWelfares();

    /**
     * 取得分派到指定村里幹事的換證通知
     * 
     * @param id
     * @return
     */
    List<AppDm> findAssignsByFirstOfficerId(String id);

    AppDm createByNotice(AppDmNotice notice);
}
