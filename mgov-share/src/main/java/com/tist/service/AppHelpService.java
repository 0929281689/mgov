package com.tist.service;

import java.io.InputStream;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.bean.AppStatistics;
import com.tist.bean.LazyAppCase;
import com.tist.domain.AppHelp;
import com.tist.domain.AppType;
import com.tist.domain.User;
import com.tist.repository.spec.AppHelpSpecification;

/**
 * 處理全部的申請案件
 * 
 * @author Franky
 */
public interface AppHelpService extends CrudService<AppHelp, String> {

    /**
     * 取得指定業務類別的最新案號
     * 
     * @param type
     *            業務類別
     * @return
     */
    String getNextAppNoByType(AppType type);

    /**
     * 取得指定人員的案件統計資訊
     * 
     * @param user
     * @return
     */
    AppStatistics getAppStatisticsByUser(User user);

    /**
     * 查詢單頁
     * 
     * @param type
     * @param user
     * @param pageable
     * @return
     */
    Page<AppHelp> findAll(String type, User user, Pageable pageable);

    /**
     * 查詢所有報表專用的明細
     * 
     * @param context
     * @return
     */
    List<LazyAppCase> findAllLazyAppCase(AppHelpSpecification.Condition condition);

    /**
     * 建立報表
     * 
     * @param condition
     * @param template
     * @return
     */
    byte[] createReport(AppHelpSpecification.Condition condition, InputStream template)
        throws Exception;

    List<AppHelp> findByPersonId(String personId);

    List<AppHelp> findByAppTypeAndPersonId(AppType appType, String id);
}
