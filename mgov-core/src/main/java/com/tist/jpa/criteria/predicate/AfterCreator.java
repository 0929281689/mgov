package com.tist.jpa.criteria.predicate;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.criteria.Predicate;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import com.tist.jpa.criteria.SimpleCondition;

/**
 * 晚於條件建立
 * 
 * @author Franky
 *
 */
@Component
public class AfterCreator implements PredicateCreator {

    @Override
    public boolean support(SimpleCondition condition) {
        return StringUtils.equals("after", condition.getOperator())
            && condition.getValue() != null
            && (condition.getValue() instanceof LocalDate
                || condition.getValue() instanceof LocalDateTime);
    }

    @Override
    public Predicate build(SimpleCondition condition) {
        Predicate predicate;
        if (condition.getValue() instanceof LocalDate) {
            predicate = condition.getBuilder().greaterThanOrEqualTo(condition.getPath(),
                (LocalDate) condition.getValue());
        } else {
            predicate = condition.getBuilder().greaterThanOrEqualTo(condition.getPath(),
                (LocalDateTime) condition.getValue());
        }
        return predicate;
    }

}
