package com.tist.service;

import java.util.List;

import com.tist.domain.Deputy;
import com.tist.domain.User;

/**
 * 簡要請假檔處理
 * 
 * @author Franky
 */
public interface DeputyService extends CrudService<Deputy, String> {

    /**
     * 刪除所有紀錄
     */
    void deleteAll();

    /**
     * 找出指定使用者所代理的所有人員資料
     * 
     * @param user
     * @return
     */
    List<User> findCurrentBusyUsersByDeputyUser(User user);
}
