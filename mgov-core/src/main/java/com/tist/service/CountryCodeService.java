package com.tist.service;

import java.util.List;
import java.util.Map;

import com.tist.bean.Address;
import com.tist.domain.CountryCode;
import com.tist.domain.CountryType;

public interface CountryCodeService extends CrudService<CountryCode, String> {

    List<CountryCode> findAll(String propertyName, Object value);

    List<CountryCode> findByCode(String code);

    List<CountryCode> findByIdNotAndCode(String id, String code);

    List<CountryCode> findByParentCode(String code);

    List<CountryCode> findByParentId(String parentId);

    List<CountryCode> findByParentIdOrderBySort(String parentId);

    /**
     * 尋找指定的上層行政單位id的資料(找鄉鎮或者村里)
     * 
     * @param parentId
     * @return
     */
    List<CountryCode> findByParentIdOrderBySortAsc(String parentId);

    List<CountryCode> findByType(CountryType type);

    List<CountryCode> findByTypeOrderBySortAsc(CountryType type);

    /**
     * 取得指定上層行政區編號對應的行政區資料
     * 
     * @param code
     * @return
     */
    Map<String, String> findMapByParentCode(String code);

    /**
     * 取得指定上層行政區編號對應的行政區與下層的行政區資料
     * 
     * @param parentNo
     * @return
     */
    Map<String, Map<String, String>> findNestedMapByParentCode(String code);

    /**
     * 取得指定村里行政區域代碼
     * 
     * @param code
     * @return
     */
    CountryCode findVillageByCode(String code);

    void initCache();

    /**
     * 解析地址
     * 
     * @param address
     * @return
     */
    Address parseAddress(String input);

    void clearCache();
}
