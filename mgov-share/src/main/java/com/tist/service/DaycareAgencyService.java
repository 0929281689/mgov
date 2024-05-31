package com.tist.service;

import java.util.Map;

import com.tist.domain.DaycareAgency;

public interface DaycareAgencyService extends CrudService<DaycareAgency, String> {

    /**
     * 取得所有托育養護機構並轉換成map
     * 
     * @return
     */
    public Map<String, String> findAllMap();
}
