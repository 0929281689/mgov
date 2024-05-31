package com.tist.repository;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.Tuple;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.support.JpaEntityInformation;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

import com.tist.util.BeanTool;
import com.tist.util.CriteriaPredicateHelper;

/**
 * BaseRepository實作，用來作為所有Repository的基礎，請勿繼承此類別，此機制透過spring data處理
 * 
 * @author Franky
 *
 * @param <T>
 * @param <ID>
 */
public class BaseRepositoryImpl<T, ID extends Serializable>
    extends SimpleJpaRepository<T, ID> implements BaseRepository<T, ID> {

    private EntityManager entityManager;

    /**
     * 
     * @param entityInformation
     * @param entityManager
     */
    public BaseRepositoryImpl(JpaEntityInformation<T, ?> entityInformation,
        EntityManager entityManager) {
        super(entityInformation, entityManager);
        this.entityManager = entityManager;
    }

    /**
     * 
     * @param domainClass
     * @param entityManager
     */
    public BaseRepositoryImpl(Class<T> domainClass, EntityManager entityManager) {
        super(domainClass, entityManager);
        this.entityManager = entityManager;
    }

    /**
     * 當作tuple使用
     * 
     * @author Franky
     *
     */
    private class QueryResult {
        List<T> list;
        Long total;
    }

    /**
     * 使用JPA Criteria API模擬Spring Data 的Pageable實作泛用型的查詢
     * 
     * @param conditions
     *            查詢條件
     * @param pageable
     *            分頁設定
     * @return
     */
    private QueryResult query(Map<String, Object> conditions, Pageable pageable) {
        QueryResult result = new QueryResult();
        int firstResult = pageable.getPageNumber() * pageable.getPageSize();
        int maxResults = pageable.getPageSize();

        // 主查詢
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<T> cq = cb.createQuery(getDomainClass());
        Root<T> from = cq.from(getDomainClass());

        CriteriaPredicateHelper<T> cpHelper = new CriteriaPredicateHelper<>(from, cq, cb);
        cq.where(cb.and(cpHelper.buildPredicates(conditions)));
        cpHelper.setOrderBy(pageable);

        TypedQuery<T> query = entityManager.createQuery(cq);
        query.setFirstResult(firstResult).setMaxResults(maxResults);
        result.list = query.getResultList();

        // 查詢總筆數
        CriteriaQuery<Long> tq = cb.createQuery(Long.class);
        Root<T> from2 = tq.from(getDomainClass());
        CriteriaPredicateHelper<T> totalHelper = new CriteriaPredicateHelper<>(from2, tq,
            cb);

        tq.select(cb.count(from2));
        tq.where(cb.and(totalHelper.buildPredicates(conditions)));
        TypedQuery<Long> countQuery = entityManager.createQuery(tq);
        result.total = countQuery.getSingleResult();

        return result;
    }

    @Override
    public T findOne(String propertyName, Object value) {
        Map<String, Object> conditions = new HashMap<>();
        conditions.put(propertyName, value);
        return findOne(conditions);
    }

    @Override
    public List<T> findAll(String propertyName, Object value) {
        Map<String, Object> conditions = new HashMap<>();
        conditions.put(propertyName, value);
        return findAll(conditions);
    }

    @Override
    public T findOne(Map<String, Object> conditions) {
        List<T> list = query(conditions, new PageRequest(0, 1)).list;
        if (list.isEmpty()) {
            return null;
        } else {
            return list.get(0);
        }
    }

    @Override
    public List<T> findAll(Map<String, Object> conditions) {
        return query(conditions, new PageRequest(0, Integer.MAX_VALUE)).list;
    }

    @Override
    public Page<T> findAll(String propertyName, Object value, Pageable pageable) {
        Map<String, Object> conditions = new HashMap<>();
        conditions.put(propertyName, value);
        return findAll(conditions, pageable);
    }

    @Override
    public Page<T> findAll(Map<String, Object> conditions, Pageable pageable) {
        QueryResult result = query(conditions, pageable);
        return new PageImpl<>(result.list, pageable, result.total);
    }

    @Override
    public List<T> queryAll(Map<String, String> conditions) {
        return findAll(convertConditions(conditions));
    }

    @Override
    public Page<T> queryAll(Map<String, String> conditions, Pageable pageable) {
        return findAll(convertConditions(conditions), pageable);
    }

    @Override
    public Map<String, Object> convertConditions(Map<String, String> conditions) {
        return BeanTool.convertWithType(conditions, getDomainClass());
    }

    @Override
    public List<Tuple> findAllTuple(Specification<T> spec) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tuple> cq = cb.createTupleQuery();
        Root<T> from = cq.from(getDomainClass());
        cq.where(spec.toPredicate(from, cq, cb));
        TypedQuery<Tuple> query = entityManager.createQuery(cq);
        return query.getResultList();
    }

    @Override
    public Tuple findOneTuple(Specification<T> spec) {
        CriteriaBuilder cb = entityManager.getCriteriaBuilder();
        CriteriaQuery<Tuple> cq = cb.createTupleQuery();
        Root<T> from = cq.from(getDomainClass());
        cq.where(spec.toPredicate(from, cq, cb));
        TypedQuery<Tuple> query = entityManager.createQuery(cq);
        query.setFirstResult(0).setMaxResults(1);
        List<Tuple> items = query.getResultList();
        if (items.isEmpty()) {
            return null;
        } else {
            return items.get(0);
        }
    }

}
