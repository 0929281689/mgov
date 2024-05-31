package com.tist.service;

import java.io.InputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

import javax.persistence.Tuple;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;

import com.tist.bean.QueryContext;
import com.tist.repository.BaseRepository;

/**
 * 基礎建檔服務
 * 
 * @author Franky
 *
 * @param <T>
 * @param <ID>
 */
public interface CrudService<T, ID extends Serializable> {

    /**
     * 設定儲藏庫
     * 
     * @param repository
     */
    void setRepository(BaseRepository<T, ID> repository);

    /**
     * 合併sumit上來的entity資料
     * 
     * @param source
     * @return
     */
    T fetchAndUpdateBy(T source);

    /**
     * 合併多筆submit上來的entity資料
     * 
     * @param sources
     * @return
     */
    List<T> fetchAndUpdateBy(List<T> sources);

    /**
     * 儲存
     * 
     * @param source
     * @return
     */
    T save(T source);

    /**
     * 刪除
     * 
     * @param target
     * @return
     */
    T delete(T target);

    /**
     * 刪除
     * 
     * @param id
     * @return
     */
    T delete(ID id);

    /**
     * 查詢單筆
     * 
     * @param id
     * @return
     */
    T findOne(ID id);

    /**
     * 查詢單筆
     * 
     * @param propertyName
     * @param value
     * @return
     */
    T findOne(String propertyName, Object value);

    /**
     * 查詢某頁紀錄
     * 
     * @param context
     * @return
     */
    Page<T> queryAll(QueryContext context);

    /**
     * 查詢全部記錄
     * 
     * @param conditions
     * @return
     */
    List<T> queryAll(Map<String, String> conditions);

    /**
     * 更新資料
     * 
     * @param source
     * @return
     */
    T update(T source);

    /**
     * 只更新屬性不為null者
     * 
     * @param source
     * @return
     */
    T updatePropertyIsNotNull(T source);

    /**
     * 取得清單報表的資料模型
     * 
     * @param conditions
     *            查詢條件
     * @return
     */
    Map<String, Object> getListReportModel(Map<String, String> conditions);

    /**
     * 製作報表
     *
     * @param conditions
     * @param excelTemplate
     * @return
     * @throws Exception
     */
    InputStream createListReport(
        Map<String, String> conditions,
        InputStream excelTemplate) throws Exception;

    /**
     * 找出符合識別碼的所有資料
     * 
     * @param ids
     * @return
     */
    List<T> findAll(Iterable<ID> ids);

    /**
     * 找出所有資料
     * 
     * @return
     */
    List<T> findAll();

    /**
     * 找出所有資料
     * 
     * @param propertyName
     * @param value
     * @return
     */
    List<T> findAll(String propertyName, Object value);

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
