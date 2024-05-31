package com.tist.service;

import com.tist.domain.AppHelp;

/**
 * 簡易版申請流程處理，手動版將流程相關處理與業務申請綁在一起
 * 
 * @author Franky
 *
 * @param <T>
 */
public interface LazyProcessService<T extends AppHelp> extends CrudService<T, String> {

    /**
     * 儲存並送件
     * 
     * @param source
     * @return
     */
    T sendToTownshipOffice(T source);

    /**
     * 公所初審同意
     * 
     * @param source
     * @return
     */
    T townshipOfficeAgree(T source);

    /**
     * 公所退件
     * 
     * @param source
     * @return
     */
    T townshipOfficeReject(T source);

    /**
     * 拋轉
     * 
     * @param source
     * @return
     */
    T sendCentralGov(T source);
}
