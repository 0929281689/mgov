package com.tist.jpa.criteria.predicate;

import javax.persistence.criteria.Predicate;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.tist.jpa.criteria.SimpleCondition;

/**
 * 相同型別條件建立
 * 
 * @author Franky
 */
@Component
public class SameTypeCreator implements PredicateCreator {

    private static final Logger LOGGER = LoggerFactory.getLogger(SameTypeCreator.class);

    @Override
    public boolean support(SimpleCondition condition) {

        return StringUtils.isEmpty(condition.getOperator())
            && StringUtils.equals("class", condition.getPropertyName())
            && condition.getValue() != null;
    }

    @Override
    public Predicate build(SimpleCondition condition) {
        Class<?> clazz = nameToClass(condition.getValue().toString());
        return condition.getBuilder().equal(condition.getFrom().type(),
            condition.getBuilder().literal(clazz));
    }

    private Class<?> nameToClass(String className) {
        Class<?> clazz = null;
        try {
            clazz = Class.forName(className);
        } catch (ClassNotFoundException e) {
            LOGGER.error(e.getMessage(), e);
        }
        return clazz;
    }

}
