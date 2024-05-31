package com.tist.service;

import com.tist.bean.sftp.SftpConfig;

/**
 * 同步已領福利
 * 
 * @author Franky
 */
public interface SyncWelfareService {

    /**
     * 執行同步
     * 
     * @param config
     */
    void execute(SftpConfig config);
}
