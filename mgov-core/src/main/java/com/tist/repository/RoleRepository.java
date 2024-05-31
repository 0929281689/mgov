package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.bean.tree.Node;
import com.tist.domain.Role;

/**
 * 角色 repo
 * 
 * @author Franky
 */
public interface RoleRepository extends BaseRepository<Role, String> {

    /**
     * 找到最上層的角色
     * 
     * @return
     */
    List<Role> findByParentIsNullOrderBySortAsc();

    /**
     * 找到指定父節點的節點
     * 
     * @param parent
     * @return
     */
    List<Role> findByParentIsOrderBySortAsc(Role parent);

    /**
     * 尋找所有節點，提供給角色管理使用
     * 
     * @return
     */
    @Query("SELECT NEW com.tist.bean.tree.Node(t.id,t.parent.id,t.name,'user')"
        + " FROM Role t  ORDER BY t.parent DESC ,t.sort ASC")
    List<Node> findAllNodes();

    /**
     * 尋找某個使用者所有角色節點資訊
     * 
     * @param userId
     * @return
     */
    @Query("SELECT t.id,t.parent.id,t.name,CASE WHEN EXISTS( "
        + "SELECT t2 FROM Role t2  "
        + "INNER JOIN t2.users u "
        + "WHERE t2 = t AND u.id = :userId "
        + ") THEN true ELSE false END "
        + "FROM Role t "
        + "ORDER BY t.parent DESC,t.sort ASC")
    List<Object[]> findNodeInfosByUserId(@Param("userId") String userId);

    /**
     * 取得有效的角色編號
     * 
     * @return
     */
    @Query("SELECT t.no FROM Role t WHERE t.disabled = FALSE OR t.disabled IS NULL")
    List<String> findActiveRoleNos();
}
