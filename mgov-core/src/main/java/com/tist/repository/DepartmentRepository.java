package com.tist.repository;

import java.util.Collection;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.bean.tree.Node;
import com.tist.domain.Department;
import com.tist.domain.DepartmentType;

/**
 * 單位Repo
 * 
 * @author Franky
 * @see http://mikehillyer.com/articles/managing-hierarchical-data-in-mysql/
 */
public interface DepartmentRepository
    extends BaseRepository<Department, String> {

    /**
     * 尋找所有單位資訊放到Node之中
     * 
     * @return
     */
    @Query("SELECT NEW com.tist.bean.tree.Node(t.id,p.id) "
        + "FROM Department t "
        + "LEFT JOIN t.parent p")
    List<Node> findAllNodes();

    /**
     * 取得單位的所屬下層單位資料
     * 
     * @param id
     *            上層單位代碼
     * @return
     */
    List<Department> findByParentIdOrderBySortAsc(String id);

    /**
     * 取得最上層的單位資料並採升冪排序
     * 
     * @return
     */
    List<Department> findByParentIsNullOrderBySortAsc();

    /**
     * 取得指定類型的單位並採升冪排序
     * 
     * @param type
     * @return
     */
    List<Department> findByTypesOrderBySortAsc(DepartmentType type);

    /**
     * 取得指定類型的單位並採升冪排序(分頁版)
     * 
     * @param type
     * @param pageable
     * @return
     */
    Page<Department> findByTypesOrderBySortAsc(
        DepartmentType type,
        Pageable pageable);

    /**
     * 透過類型與縣市代碼取得單筆單位資料
     * 
     * @param type
     * @param cityCode
     * @return
     */
    Department findOneByTypesAndCityCode(DepartmentType type, String cityCode);

    /**
     * 依照departmentType集合和大於等於left區間找尋資料
     * 
     * @param left
     * @param right
     * @param departmentTypes
     * @param name
     * @return
     */
    List<Department> findByLeftBetweenAndTypesInAndNameLike(
        Integer left,
        Integer right,
        Collection<DepartmentType> departmentTypes,
        String name);

    /**
     * 取得指定left範圍的單位代碼
     * 
     * @param left
     * @param right
     * @param types
     * @return
     */
    @Query("SELECT t.id FROM Department t INNER JOIN t.types t2 WHERE t2 IN :types AND t.left BETWEEN :left AND :right")
    List<String> findIdByLeftBetweenAndTypesIn(
        @Param("left") Integer left,
        @Param("right") Integer right,
        @Param("types") Collection<DepartmentType> types);
}
