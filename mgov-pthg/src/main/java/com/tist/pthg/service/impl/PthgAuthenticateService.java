package com.tist.pthg.service.impl;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.tist.bean.api.OtpResult;
import com.tist.constant.Code;
import com.tist.domain.PublicServant;
import com.tist.domain.User;
import com.tist.service.AuthenticateService;
import com.tist.service.CountryCodeService;
import com.tist.service.DepartmentService;
import com.tist.service.PublicServantService;
import com.tist.service.RoleService;
import com.tist.service.UserService;

@Transactional
@Service("com.tist.pthg.service.PthgAuthenticateService")
public class PthgAuthenticateService implements AuthenticateService {

    @Resource
    private UserService userService;

    @Resource
    private PublicServantService publicServantService;

    @Resource
    private DepartmentService departmentService;

    @Resource
    private RoleService roleService;

    @Resource
    private CountryCodeService countryCodeService;

    @Override
    public OtpResult createOtp(String userId, String password) {
        OtpResult result = new OtpResult();
        User user = getUserAndCreateIfNotExists(userId, password);
        result.setCode(Code.OK);
        result.setMessage("成功");
        if (user instanceof PublicServant) {
            PublicServant ps = publicServantService.createOtp((PublicServant) user);
            result.setOtp(ps.getOtp());
        } else {
            result.setCode(Code.NOT_PUBLIC_SERVANT_ACCOUNT);
            result.setMessage("非公務帳號無法取得通行碼");
        }

        return result;
    }

    /**
     * 取得使用者，如果使用者不存在順便建立
     * 
     * @param userId
     * @return
     */
    @Override
    public User getUserAndCreateIfNotExists(String userId, String password) {
        return userService.findOne("userId", userId);
    }

}