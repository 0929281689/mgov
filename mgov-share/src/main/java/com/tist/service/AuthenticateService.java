package com.tist.service;

import com.tist.bean.api.OtpResult;
import com.tist.domain.User;

/**
 * 認證服務
 * 
 * @author Franky
 */
public interface AuthenticateService {

    /**
     * 驗證帳號密碼後，建立OTP
     * 
     * @param userId
     *            帳號
     * @param password
     *            密碼
     * @return
     */
    OtpResult createOtp(String userId, String password);

    /**
     * 取得使用者，如果不存在則順便建立
     * 
     * @param userId
     * @param password
     * @return
     */
    User getUserAndCreateIfNotExists(String userId, String password);
}
