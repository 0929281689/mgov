package com.tist.repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;

import com.tist.domain.QuestionnaireMain;

public interface QuestionnaireMainRepository
    extends BaseRepository<QuestionnaireMain, String> {

    /**
     * 查詢目前有效的問卷調查(日期區間符合系統日期者)
     * 
     * @return
     */
    @Query("SELECT t FROM QuestionnaireMain t "
        + "WHERE t.startDate <= CURRENT_DATE() "
        + "AND t.stopDate >= CURRENT_DATE() OR t.stopDate IS NULL")
    List<QuestionnaireMain> findActives();
}
