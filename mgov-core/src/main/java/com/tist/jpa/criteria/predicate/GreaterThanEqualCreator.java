package com.tist.jpa.criteria.predicate;

import javax.persistence.criteria.Predicate;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.tist.jpa.criteria.SimpleCondition;

/**
 * 大於等於條件建立
 * 
 * @author Franky
 *
 */
@Component
public class GreaterThanEqualCreator implements PredicateCreator {

    @Override
    public boolean support(SimpleCondition condition) {
        return StringUtils.equals(condition.getOperator(), "ge")
            && condition.getValue() != null
            && condition.getValue() instanceof String;
    }

    @Override
    public Predicate build(SimpleCondition condition) {
        return condition.getBuilder().greaterThanOrEqualTo(
            condition.getPath(),
            (String) condition.getValue());
    }

}
