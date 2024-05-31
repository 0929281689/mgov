package com.tist.service;

import java.util.Map;

import com.tist.domain.KpiWeight;

/**
 * KPI權重
 * 
 * @author Franky
 */
public interface KpiWeightService extends CrudService<KpiWeight, String> {

    /**
     * 建立預設權重
     * 
     * @param year
     * @return
     */
    KpiWeight createDefault(String year);

    /**
     * 將所有設定轉換成以年度為key的Map
     * 
     * @return
     */
    Map<String, KpiWeight> findAllMap();
}
