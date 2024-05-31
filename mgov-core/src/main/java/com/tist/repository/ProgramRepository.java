package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.bean.tree.Node;
import com.tist.domain.Program;

/**
 * 選單管理
 * 
 * @author Franky
 *
 */
public interface ProgramRepository extends BaseRepository<Program, String> {

    /**
     * 找到最上層的選單
     * 
     * @return
     */
    List<Program> findByParentIsNullOrderBySortAsc();

    /**
     * 找到指定父節點且排序大於等於指定值
     * 
     * @param parent
     * @return
     */
    List<Program> findByParentIsOrderBySortAsc(Program parent);

    /**
     * 尋找所有選單並轉換成Node型態
     * 
     * @return
     */
    @Query("SELECT NEW com.tist.bean.tree.Node(t.id,t.parent.id,t.name,t.icon) "
        + " FROM Program t  ORDER BY t.parent DESC ,t.sort ASC")
    List<Node> findAllNodes();

    /**
     * 尋找指定角色的選單資訊
     * 
     * @param roleId
     * @return
     */
    @Query("SELECT t.id,t.parent.id,t.name,t.icon,a, "
        + "CASE WHEN p IS NOT NULL AND a2 IS NULL THEN true "
        + "WHEN p IS NOT NULL AND a2 IS NOT NULL THEN VALUE(a2) "
        + "ELSE false "
        + "END AS s "
        + "FROM Program t "
        + "LEFT JOIN  t.actions a "
        + "LEFT JOIN t.rules r "
        + "ON r.role.id= :roleId "
        + "LEFT JOIN r.program p "
        + "LEFT JOIN r.actions a2 "
        + "ON KEY(a2) = a "
        + "ORDER BY t.parent DESC,t.sort ")
    List<Object[]> findNodeInfosByRole(@Param("roleId") String roleId);

    /**
     * 找出指定使用者的選單資訊
     * 
     * @return
     */
    @Query("SELECT DISTINCT t.id,t.parent.id,t.name,t.icon,t.url,t.sort "
        + "FROM Program t "
        + "INNER JOIN t.rules rule "
        + "INNER JOIN rule.role r "
        + "INNER JOIN r.users u "
        + "LEFT JOIN rule.actions a "
        + "LEFT JOIN t.children c "
        + "LEFT JOIN c.rules crule "
        + "LEFT JOIN crule.role cr "
        + "LEFT JOIN cr.users cu "
        + "LEFT JOIN crule.actions a2 "
        + "WHERE (u.id = :userId OR "
        + "cu.id= :userId) "
        + "AND (a = true OR  a IS NULL ) "
        + "AND (a2 = true OR a2 IS NULL) "
        + "ORDER BY t.parent DESC ,t.sort ASC")
    List<Object[]> findMenusByUserId(@Param("userId") String userId);

    /**
     * 取得所有有效的後台網址規則
     * 
     * @return
     */
    @Query("SELECT CASE WHEN a IS NULL THEN t.url "
        + "ELSE CONCAT(t.url,'/',a) END   "
        + "FROM Program t "
        + "LEFT JOIN t.actions a "
        + "WHERE (t.disabled = FALSE "
        + "OR t.disabled IS NULL) "
        + "AND t.url LIKE '/%'")
    List<String> findActiveUrlPatterns();
}
