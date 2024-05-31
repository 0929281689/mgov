package com.tist.service;

import java.util.List;
import java.util.Map;

import com.tist.domain.SysConfig;

public interface SysConfigService extends CrudService<SysConfig, String> {

    List<SysConfig> findByParentIsNullOrderBySortAsc();

    /**
     * 找到指定上層參數編號的所有子參數
     * 
     * @param no
     * @return
     */
    List<SysConfig> findByParentNoOrderBySortAsc(String no);

    Map<String, String> findMapByParentNo(String string);

    /**
     * 透過上層節點與編號取得指定代碼
     * 
     * @param parent
     * @param no
     * @return
     */
    SysConfig findOneByParentAndNo(SysConfig parent, String no);

    /**
     * 透過上層節點編號與編號取得指定代碼
     * 
     * @param parentNo
     * @param no
     * @return
     */
    SysConfig findOneByParentNoAndNo(String parentNo, String no);

    /**
     * 取得上層代碼編號相識的所有代碼資料
     * 
     * @param no
     * @return
     */
    List<SysConfig> findAllByParentNoLike(String no);

    /**
     * 透過上上層的編號與上層編號取得對應的代碼
     * 
     * @param grandparentNo
     * @param parentNo
     * @return
     */
    List<SysConfig> findAllByParentsNo(String grandparentNo, String parentNo);

    /**
     * 透過上層編號與關鍵字取得對應的代碼
     * 
     * @param parentNo
     * @param keyword
     * @return
     */
    SysConfig findByParentNoAndKeyword(String parentNo, String keyword);

    /**
     * 透過上層編號與關鍵字取得對應的代碼
     * 
     * @param parentNo
     * @param keywords
     * @return
     */
    List<SysConfig> findAllByParentNoAndKeywords(String parentNo, List<String> keywords);

    /**
     * 透過上層編號與關鍵字取得對應的代碼
     * 
     * @param parentNo
     * @param keywords
     * @return
     */
    List<SysConfig> findAllByParentNoAndKeywords(String parentNo, String keywords);

    /**
     * 透過上層編號與關鍵字取得對應的代碼
     * 
     * @param parentNo
     * @param keywords
     * @return
     */
    List<SysConfig> findAllByParentNoStartWithAndKeywords(
        String parentNo,
        List<String> keywords);

    /**
     * 透過上層編號與關鍵字取得對應的代碼
     * 
     * @param parentNo
     * @param keywords
     * @return
     */
    List<SysConfig> findAllByParentNoStartWithAndKeywords(
        String parentNo,
        String keywords);
}
