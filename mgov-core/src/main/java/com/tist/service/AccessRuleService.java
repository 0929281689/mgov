package com.tist.service;

import java.util.List;
import java.util.Map;

import com.tist.bean.SimpleRule;
import com.tist.domain.AccessRule;
import com.tist.domain.Role;

/**
 * 存取權限處理
 * 
 * @author Franky
 *
 */
public interface AccessRuleService extends CrudService<AccessRule, String> {

    /**
     * 更新存取權限
     * 
     * @param roleId
     *            角色id
     * @param programActions
     *            選單id與action組成的特殊字串，有可能只有選單id或者選單id+_+action
     */
    void updateByRoleIdAndProgramActions(String roleId, List<String> programActions);

    /**
     * 取得指定角色的選單與可執行動作
     * 
     * @param role
     * @return
     */
    Map<String, Boolean> findProgramActionsByRole(Role role);

    /**
     * 取得所有有效的後台網址規則
     * 
     * @return
     */
    List<SimpleRule> findAllSimpleRules();
}
