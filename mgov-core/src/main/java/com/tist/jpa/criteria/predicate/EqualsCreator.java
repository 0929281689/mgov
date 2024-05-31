package com.tist.jpa.criteria.predicate;

import javax.persistence.criteria.Predicate;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.tist.jpa.criteria.SimpleCondition;

/**
 * 等於條件建立
 * 
 * @author Franky
 */
@Component
public class EqualsCreator implements PredicateCreator {

    @Override
    public boolean support(SimpleCondition condition) {
        return StringUtils.isEmpty(condition.getOperator())
            && !StringUtils.equals("class", condition.getPropertyName())
            && condition.getValue() != null;

    }

    @Override
    public Predicate build(SimpleCondition condition) {
        return condition.getBuilder().equal(condition.getPath(), condition.getValue());
    }

}
