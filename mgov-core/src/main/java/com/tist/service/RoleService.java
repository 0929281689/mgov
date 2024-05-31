package com.tist.service;

import java.util.List;

import com.tist.bean.tree.Node;
import com.tist.domain.Role;
import com.tist.domain.User;

/**
 * 角色處理
 * 
 * @author Franky
 *
 */
public interface RoleService extends CrudService<Role, String> {

    /**
     * 找到最上層的角色
     * 
     * @return
     */
    List<Role> findByParentIsNullOrderBySortAsc();

    /**
     * 更名
     * 
     * @param id
     * @param name
     * @return
     */
    boolean rename(String id, String name);

    /**
     * 移動
     * 
     * @param id
     * @param parentId
     * @param sort
     * @return
     */
    boolean move(String id, String parentId, Integer sort);

    /**
     * 尋找所有節點，提供給角色管理使用
     * 
     * @return
     */
    List<Node> findAllNodes();

    /**
     * 尋找某個使用者所有角色節點資訊
     * 
     * @param userId
     * @return
     */
    List<Node> findAllNodesByUser(User user);

    /**
     * 更新所有角色的left與right值
     */
    void updateAllLeftAndRight();
}
