package com.tist.service;

import com.tist.domain.WelfareRecord;

public interface WelfareRecordService extends CrudService<WelfareRecord, String> {

    /**
     * 判斷案號是否已存在
     * 
     * @param appNo
     * @return
     */
    boolean appNoExists(String appNo);
}
