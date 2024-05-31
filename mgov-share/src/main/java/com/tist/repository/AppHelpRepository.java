package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.tist.domain.AppHelp;
import com.tist.domain.AppType;

/**
 * AppHelp儲藏庫
 * 
 * @author Franky
 */
public interface AppHelpRepository extends BaseRepository<AppHelp, String> {

    /**
     * 查詢符合前綴字規則的最大案號
     * 
     * @param prefix
     *            前綴字
     * @return
     */
    @Query("SELECT MAX(t.appNo) FROM AppHelp t " + "WHERE t.appNo LIKE CONCAT(:prefix,'_____')")
    String findMaxAppNoByPrefix(@Param("prefix") String prefix);

    /**
     * 
     * @param id
     *            身分證字號
     * @return
     */
    List<AppHelp> findByAppPersonPersonId(String id);

    /**
     * 
     * @param appType
     *            申請案件類別
     * @param id
     *            身分證字號
     * @return
     */
    List<AppHelp> findByAppTypeAndAppPersonPersonId(AppType appType, String id);
}