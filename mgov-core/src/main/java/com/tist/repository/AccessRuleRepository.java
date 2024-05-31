package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

import com.tist.bean.SimpleRule;
import com.tist.domain.AccessRule;

public interface AccessRuleRepository extends BaseRepository<AccessRule, String> {

    /**
     * 取得所有角色與允許存取的網址規則
     * 
     * @return
     */
    @Query("SELECT NEW com.tist.bean.SimpleRule( "
        + "r.no,CASE WHEN a IS NULL THEN p.url "
        + "ELSE CONCAT(p.url,'/',key(a)) END)  "
        + "FROM AccessRule t "
        + "INNER JOIN t.program p "
        + "INNER JOIN t.role r "
        + "LEFT JOIN t.actions a "
        + "WHERE p.url LIKE '/%' "
        + "AND (a IS NULL OR a = true)")
    List<SimpleRule> findAllSimpleRules();
}
