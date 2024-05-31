package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.domain.AppDm;
import com.tist.domain.AppHelpStatus;

/**
 * 身心障礙手冊
 * 
 * @author Franky
 */
public interface AppDmRepository extends BaseRepository<AppDm, String> {

    /**
     * 取得分派到指定村里幹事身障換證通知
     * 
     * @param id
     *            村里幹事識別碼
     * @return
     */
    List<AppDm> findAllByFirstOfficerIdAndStatus(String id, AppHelpStatus status);

    @Query("SELECT t FROM AppDm t "
        + "INNER JOIN t.notice n "
        + "WHERE n.completed IS NULL "
        + "AND n.assignUser.id= :id ")
    List<AppDm> findAssignsByFirstOfficerId(@Param("id") String id);
}
