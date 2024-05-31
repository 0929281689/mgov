package com.tist.service;

import com.tist.domain.CountryCode;
import com.tist.domain.PublicServant;
import com.tist.domain.User;
import com.tist.util.PermitHelper;

/**
 * 公務帳號管理
 * 
 * @author Franky
 */
public interface PublicServantService extends CrudService<PublicServant, String> {

    /**
     * 取得指定使用者對應的權限小幫手
     * 
     * @param user
     * @return
     */
    PermitHelper findPermitHelperByUser(User user);

    /**
     * 建立OTP
     * 
     * @param publicServant
     * @return
     */
    PublicServant createOtp(PublicServant publicServant);

    /**
     * 驗證OTP
     * 
     * @param publicServant
     * @param otp
     * @return
     */
    int verifyOtp(PublicServant publicServant, String otp);

    /**
     * 透過鄉鎮與村里取得推薦第一線公務帳號，先判斷村里，如果找不到再找鄉鎮，如果鄉鎮也找不到則尋找縣市管理者
     * 
     * @param town
     * @param village
     * @return
     */
    PublicServant findRecommendFirstOfficer(CountryCode town, CountryCode village);

    PublicServant findByUserId(String userId);
}
