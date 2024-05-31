package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.domain.SysConfig;

public interface SysConfigRepository extends BaseRepository<SysConfig, String> {

    /**
     * 找到parent為null的資料
     * 
     * @return
     */
    List<SysConfig> findByParentIsNullOrderBySortAsc();

    /**
     * 找到指定上層參數編號的所有子參數
     * 
     * @param no
     * @return
     */
    List<SysConfig> findByParentNoOrderBySortAsc(String no);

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
    @Query("SELECT t FROM SysConfig t "
        + "WHERE t.parent.parent.no=:grandparentNo "
        + "AND t.parent.no = :parentNo "
        + "ORDER By t.sort ASC")
    List<SysConfig> findAllByParentsNo(
        @Param("grandparentNo") String grandparentNo,
        @Param("parentNo") String parentNo);

    /**
     * 透過上層編號與關鍵字取得對應的代碼
     * 
     * @param parentNo
     * @param keyword
     * @return
     */
    @Query("SELECT t FROM SysConfig t "
        + " WHERE t.parent.no = :parentNo "
        + " AND (t.no=:keyword OR t.name=:keyword)")
    SysConfig findByParentNoAndKeyword(
        @Param("parentNo") String parentNo,
        @Param("keyword") String keyword);

    /**
     * 透過上層編號與關鍵字取得對應的代碼
     * 
     * @param parentNo
     * @param keywords
     * @return
     */
    @Query("SELECT t FROM SysConfig t "
        + " WHERE t.parent.no = :parentNo "
        + " AND (t.no IN :keywords OR t.name IN :keywords)")
    List<SysConfig> findAllByParentNoAndKeywords(
        @Param("parentNo") String parentNo,
        @Param("keywords") List<String> keywords);

    /**
     * 透過上層編號與關鍵字取得對應的代碼
     * 
     * @param parentNo
     * @param keywords
     * @return
     */
    @Query("SELECT t FROM SysConfig t "
        + " WHERE t.parent.no LIKE CONCAT(:parentNo,'%') "
        + " AND (t.no IN :keywords OR t.name IN :keywords)")
    List<SysConfig> findAllByParentNoStartWithAndKeywords(
        @Param("parentNo") String parentNo,
        @Param("keywords") List<String> keywords);
}
