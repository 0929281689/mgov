package com.tist.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Optional;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Join;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;

import com.tist.jpa.criteria.SimpleCondition;
import com.tist.jpa.criteria.predicate.PredicateCreatorBuilder;

/**
 * JPA Criteria API 條件小幫手
 * 
 * @author Franky
 *
 * @param <T>
 */
public class CriteriaPredicateHelper<T> {

    private Root<T> root;
    private CriteriaQuery<?> query;
    private CriteriaBuilder cb;
    private PredicateCreatorBuilder predicateCreatorBuilder = null;

    /**
     * @param root
     * @param query
     * @param cb
     */
    public CriteriaPredicateHelper(Root<T> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
        this.root = root;
        this.query = query;
        this.cb = cb;
    }

    /**
     * 設定排序
     * 
     * @param pageable
     */
    public void setOrderBy(Pageable pageable) {
        query.orderBy(buildOrders(pageable.getSort()));
    }

    /**
     * 建立查詢條件
     * 
     * @param cb
     * @param from
     * @param conditions
     * @return
     */
    public Predicate[] buildPredicates(Map<String, Object> conditions) {
        if (null == predicateCreatorBuilder) {
            predicateCreatorBuilder = SpringUtils.getBean(PredicateCreatorBuilder.class);
        }
        List<Predicate> predicates = new ArrayList<>();

        for (Entry<String, Object> entry : conditions.entrySet()) {
            String propertyName;
            String operator = null;

            if (StringUtils.contains(entry.getKey(), "-")) {
                operator = StringUtils.substringBefore(entry.getKey(), "-");
                propertyName = StringUtils.substringAfter(entry.getKey(), "-");
            } else {
                propertyName = entry.getKey();
            }
            SimpleCondition sc = new SimpleCondition();
            sc.setBuilder(cb);
            sc.setFrom(root);
            sc.setOperator(operator);
            sc.setPropertyName(propertyName);
            sc.setValue(entry.getValue());
            Optional<Predicate> predicate = buildPredicate(sc);
            if (predicate.isPresent()) {
                predicates.add(predicate.get());
            }
        }
        return predicates.toArray(new Predicate[] {});
    }

    /**
     * 建立單一查詢條件
     * 
     * @param condition
     *            查詢條件
     * @return
     */
    private Optional<Predicate> buildPredicate(SimpleCondition condition) {

        Optional<Predicate> predicate;
        String propertyName = condition.getPropertyName();
        if (StringUtils.contains(propertyName, ".")) {
            String parentProperty = StringUtils.substringBefore(propertyName, ".");
            String childProperty = StringUtils.substringAfter(propertyName, ".");
            Join<?, ?> join = condition.getFrom().join(parentProperty);
            SimpleCondition childCondition = new SimpleCondition();
            BeanUtils.copyProperties(condition, childCondition);
            childCondition.setFrom(join);
            childCondition.setPropertyName(childProperty);
            predicate = buildPredicate(childCondition);
        } else {
            predicate = predicateCreatorBuilder.build(condition);
        }
        return predicate;
    }

    /**
     * 建立排序
     * 
     * @param cb
     * @param from
     * @param sort
     * @return
     */
    public List<Order> buildOrders(Sort sort) {
        List<Order> orders = new ArrayList<>();
        if (null != sort) {
            Iterator<org.springframework.data.domain.Sort.Order> iterator = sort.iterator();
            while (iterator.hasNext()) {
                org.springframework.data.domain.Sort.Order order = iterator.next();
                if (order.getDirection() == Direction.ASC) {
                    orders.add(cb.asc(root.get(order.getProperty())));
                } else {
                    orders.add(cb.desc(root.get(order.getProperty())));
                }
            }
        }
        return orders;
    }
}
