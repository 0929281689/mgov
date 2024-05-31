package com.tist.jpa.criteria.predicate;

import java.util.Collection;

import javax.persistence.criteria.Predicate;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.tist.jpa.criteria.SimpleCondition;

/**
 * IN條件建立
 * 
 * @author Franky
 */
@Component
public class InCreator implements PredicateCreator {

    @Override
    public boolean support(SimpleCondition condition) {
        return StringUtils.equals("in", condition.getOperator())
            && condition.getValue() != null
            && condition.getValue() instanceof Collection;
    }

    @Override
    public Predicate build(SimpleCondition condition) {
        return condition.getPath().in(condition.getValue());
    }

}
