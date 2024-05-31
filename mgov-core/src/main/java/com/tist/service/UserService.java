package com.tist.service;

import java.util.Map;

import com.tist.domain.User;

/**
 * 使用者資料處理
 * 
 * @author Franky
 *
 */
public interface UserService extends CrudService<User, String> {

    /**
     * 
     * 撈取所有人的資料將資料轉換Map
     * 
     * @return
     */
    Map<String, String> findAllUserName();

    /**
     * 透過帳號取得使用者資訊
     * 
     * @param userId
     * @return
     */
    User findByUserId(String userId);
}
