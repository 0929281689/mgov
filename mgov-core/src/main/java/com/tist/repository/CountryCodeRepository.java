package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.domain.CountryCode;
import com.tist.domain.CountryType;

/**
 * 行政區儲藏庫
 * 
 * @author Franky
 *
 */
public interface CountryCodeRepository extends BaseRepository<CountryCode, String> {

    /**
     * 依照非id與此code尋找資料，主要是後台新增前用來判斷是否有同樣的code
     * 
     * @param code
     * @return
     */
    List<CountryCode> findByCode(String code);

    /**
     * 依照非id與此code尋找資料，主要是後台更新前用來判斷是否有同樣的code
     * 
     * @param id
     * @param code
     * @return
     */
    List<CountryCode> findByIdNotAndCode(String id, String code);

    /**
     * 依照parent_id尋找資料
     * 
     * @param parentId
     * @return
     */
    List<CountryCode> findByParentId(String parentId);

    /**
     * 尋找指定上層行政區的下層行政區資料
     * 
     * @param parentId
     * @return
     */
    List<CountryCode> findByParentIdOrderBySort(String parentId);

    /**
     * 尋找指定的上層行政單位id的資料
     * 
     * @param parentId
     * @return
     */
    List<CountryCode> findByParentIdOrderBySortAsc(String parentId);

    /**
     * 依照type尋找資料
     * 
     * @param type
     * @return
     */
    List<CountryCode> findByType(CountryType type);

    /**
     * 
     * @param type
     * @return
     */
    List<CountryCode> findByTypeOrderBySortAsc(CountryType type);

    /**
     * 取得指定上層行政區編號對應的行政區資料
     * 
     * @param code
     * @return
     */
    @EntityGraph("with-children")
    List<CountryCode> findDistinctByParentCode(String code);

    @Query("SELECT t FROM CountryCode t "
        + "INNER JOIN  t.parent p "
        + "INNER JOIN  p.parent p2 "
        + "WHERE t.code=:code")
    CountryCode findVillageByCode(@Param("code") String code);
}
