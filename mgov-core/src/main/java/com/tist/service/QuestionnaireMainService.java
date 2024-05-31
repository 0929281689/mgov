package com.tist.service;

import java.util.List;

import com.tist.domain.QuestionnaireMain;

public interface QuestionnaireMainService extends CrudService<QuestionnaireMain, String> {

    /**
     * 查詢目前有效的問卷調查(日期區間符合系統日期者)
     * 
     * @return
     */
    List<QuestionnaireMain> findActives();
}
