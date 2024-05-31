package com.tist.repository;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

import javax.persistence.Tuple;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;

/**
 * 共用版的Repository
 * 
 * @author Franky
 *
 * @param <T>
 * @param <ID>
 */
@NoRepositoryBean
public interface BaseRepository<T, ID extends Serializable>
    extends JpaRepository<T, ID>, JpaSpecificationExecutor<T> {

    /**
     * 透過指定屬性與值取得一筆資料
     * 
     * @param propertyName
     *            屬性名稱
     * @param value
     *            屬性值
     * @return
     */
    T findOne(String propertyName, Object value);

    /**
     * 透過指定條件取得單筆資料
     * 
     * @param conditions
     *            條件，屬性名稱當key，屬性值當value
     * 
     * @return
     */
    T findOne(Map<String, Object> conditions);

    /**
     * 透過指定屬性與值取得所有符合的資料
     * 
     */
    List<T> findAll();

    /**
     * 透過指定屬性與值取得所有符合的資料
     * 
     * @param propertyName
     *            屬性名稱
     * @param value
     *            屬性值
     * @return
     */
    List<T> findAll(String propertyName, Object value);

    /**
     * 透過指定屬性與值取得所有符合的資料
     * 
     * @param propertyName
     *            屬性名稱
     * @param value
     *            屬性值
     * @param pageable
     *            分頁設定
     * @return
     */
    Page<T> findAll(String propertyName, Object value, Pageable pageable);

    /**
     * 取得所有符合條件的資料
     * 
     * @param conditions
     *            條件，屬性名稱當key，屬性值當value
     * 
     * @return
     */
    List<T> findAll(Map<String, Object> conditions);

    /**
     * 取得所有符合條件的資料
     * 
     * @param conditions
     *            條件，屬性名稱當key，屬性值當value
     * @param pageable
     *            分頁設定
     * @return
     */
    Page<T> findAll(Map<String, Object> conditions, Pageable pageable);

    /**
     * 取得所有符合條件的資料
     * 
     * @param conditions
     *            條件，屬性名稱當key，屬性值當value
     * 
     * @return
     */
    List<T> queryAll(Map<String, String> conditions);

    /**
     * 取得所有符合條件的資料
     * 
     * @param conditions
     *            條件，屬性名稱當key，屬性值當value
     * @param pageable
     *            分頁設定
     * @return
     */
    Page<T> queryAll(Map<String, String> conditions, Pageable pageable);

    /**
     * 將查詢條件值轉換成原生型態
     * 
     * @param conditions
     * @return
     */
    Map<String, Object> convertConditions(Map<String, String> conditions);

    /**
     * 不查詢整個Entity時使用
     * 
     * @param spec
     * @return
     */
    List<Tuple> findAllTuple(Specification<T> spec);

    /**
     * 取得單筆非Entity查詢
     * 
     * @param spec
     * @return
     */
    Tuple findOneTuple(Specification<T> spec);

}
