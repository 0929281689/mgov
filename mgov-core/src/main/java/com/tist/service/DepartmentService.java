package com.tist.service;

import java.util.Collection;
import java.util.List;

import com.tist.domain.Department;
import com.tist.domain.DepartmentType;

/**
 * 單位管理
 * 
 * @author Franky
 */
public interface DepartmentService extends CrudService<Department, String> {

    List<Department> findByParentIdOrderBySortAsc(String id);

    List<Department> findByParentIsNullOrderBySortAsc();

    List<Department> findByTypesOrderBySortAsc(DepartmentType type);

    /**
     * 更新所有單位的left與right
     */
    void updateAllLeftAndRight();

    List<Department> findByLeftBetweenAndTypesInAndNameLike(
        Integer left,
        Integer right,
        Collection<DepartmentType> departmentTypes,
        String name);

    /**
     * 取得指定left範圍的單位代碼
     * 
     * @param types
     * @param left
     * @param right
     * @return
     */
    List<String> findIdByLeftBetweenAndTypesIn(
        Integer left,
        Integer right,
        Collection<DepartmentType> types);

    /**
     * 取得指定left範圍的單位代碼
     * 
     * @param types
     * @param left
     * @param right
     * @return
     */
    List<String> findIdByLeftBetweenAndTypesIn(
        Integer left,
        Integer right,
        DepartmentType... types);
}
