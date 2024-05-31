package com.tist.jpa.criteria.predicate;

import javax.persistence.criteria.Predicate;

import com.tist.jpa.criteria.SimpleCondition;

/**
 * JPA Criteria 查詢條件建立者介面
 * 
 * @author Franky
 *
 */
public interface PredicateCreator {

    /**
     * 是否支援此條件
     * 
     * @param condition
     * @return
     */
    boolean support(SimpleCondition condition);

    /**
     * 建立條件
     * 
     * @param condition
     * @return
     */
    Predicate build(SimpleCondition condition);
}
