package com.tist.service;

import com.tist.domain.MobileApp;

/**
 * App封裝檔管理
 * 
 * @author Franky
 */
public interface MobileAppService extends CrudService<MobileApp, String> {

    /**
     * 取得指定封裝檔的最新版本號
     * 
     * @param name
     *            封裝檔名稱
     * @return
     */
    String findLastVersionByPackageName(String name);

    /**
     * 取得最新的封裝檔
     * 
     * @param name
     * @return
     */
    MobileApp findLastByPackageName(String name);
}
