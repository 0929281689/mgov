package com.tist.jpa.criteria.predicate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.annotation.Resource;
import javax.persistence.criteria.Predicate;

import org.springframework.stereotype.Component;

import com.tist.jpa.criteria.SimpleCondition;

/**
 * 建立查詢條件
 * 
 * @author Franky
 *
 */
@Component
public class PredicateCreatorBuilder {

    /**
     * 利用Spring注入的特性，如果是注入到集合，則會將符合型態的所有instance注入，這樣方便以後增加運算符號而不需要調整此程式
     */
    @Resource
    private List<PredicateCreator> predicateCreators;

    /**
     * 初始化
     */
    public PredicateCreatorBuilder() {
        predicateCreators = new ArrayList<>();
    }

    /**
     * 建立查詢條件
     * 
     * @param condition
     * @return
     */
    public Optional<Predicate> build(SimpleCondition condition) {
        Predicate predicate = null;
        for (PredicateCreator creator : predicateCreators) {
            if (creator.support(condition)) {
                predicate = creator.build(condition);
                break;
            }
        }
        return Optional.ofNullable(predicate);
    }
}
