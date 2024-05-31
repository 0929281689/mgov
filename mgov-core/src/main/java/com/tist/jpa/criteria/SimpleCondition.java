package com.tist.jpa.criteria;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.From;
import javax.persistence.criteria.Path;

/**
 * 紀錄單筆查詢條件
 * 
 * @author Franky
 *
 */
public class SimpleCondition {

    private CriteriaBuilder builder;
    private From<?, ?> from;
    private String operator;
    private String propertyName;
    private Object value;

    public <Y> Path<Y> getPath() {
        return from.<Y>get(propertyName);
    }

    public CriteriaBuilder getBuilder() {
        return builder;
    }

    public void setBuilder(CriteriaBuilder builder) {
        this.builder = builder;
    }

    public From<?, ?> getFrom() {
        return from;
    }

    public void setFrom(From<?, ?> from) {
        this.from = from;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getPropertyName() {
        return propertyName;
    }

    public void setPropertyName(String propertyName) {
        this.propertyName = propertyName;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

}
