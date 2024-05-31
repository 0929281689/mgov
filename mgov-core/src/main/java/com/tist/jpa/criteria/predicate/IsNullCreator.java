package com.tist.jpa.criteria.predicate;

import java.util.Objects;

import javax.persistence.criteria.Predicate;

import org.springframework.stereotype.Component;

import com.tist.jpa.criteria.SimpleCondition;

/**
 * 空值條件建立
 * 
 * @author Franky
 */
@Component
public class IsNullCreator implements PredicateCreator {

    @Override
    public boolean support(SimpleCondition condition) {
        Objects.requireNonNull(condition);
        return null == condition.getValue();
    }

    @Override
    public Predicate build(SimpleCondition condition) {
        Objects.requireNonNull(condition);
        return condition.getBuilder().isNull(condition.getPath());
    }

}
