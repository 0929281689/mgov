package com.tist.bean.sftp;

import com.tist.service.SyncWelfareService;

/**
 * 同步設定
 * 
 * @author Franky
 */
public class Config {

    /** 執行同步的服務 */
    private Class<SyncWelfareService> service;

    /** SFTP 設定 */
    private SftpConfig sftp;

    public Class<SyncWelfareService> getService() {
        return service;
    }

    public void setService(Class<SyncWelfareService> service) {
        this.service = service;
    }

    public SftpConfig getSftp() {
        return sftp;
    }

    public void setSftp(SftpConfig sftp) {
        this.sftp = sftp;
    }

}
