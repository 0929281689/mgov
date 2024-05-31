package com.tist.security.authentication;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import com.tist.constant.Code;
import com.tist.domain.PublicServant;
import com.tist.security.otp.OtpAuthenticationDetails;
import com.tist.security.otp.OtpExpiredException;
import com.tist.security.otp.OtpInvalidException;
import com.tist.service.PublicServantService;

@Component("com.tist.security.authentication.PthgAuthenticationProvider")
public class PthgAuthenticationProvider extends DaoAuthenticationProvider {

    @Resource
    private PublicServantService publicServantService;

    @Resource
    private UserDetailsService userDetailsService;

    @PostConstruct
    public void init() {
        setUserDetailsService(userDetailsService);
    }

    @Override
    protected void additionalAuthenticationChecks(
        UserDetails userDetails,
        UsernamePasswordAuthenticationToken authentication) throws AuthenticationException {
        Object obj = authentication.getDetails();
        if (!(obj instanceof OtpAuthenticationDetails)) {
            throw new InsufficientAuthenticationException("otp details not found!");
        }
        OtpAuthenticationDetails details = (OtpAuthenticationDetails) obj;
        PublicServant user = publicServantService.findOne("userId", authentication.getName());
        // 公務帳號才需要驗OTP
        if (user != null) {
            int ret = publicServantService.verifyOtp(user, details.getOtp());
            if (ret == Code.OTP_INVALID) {
                throw new OtpInvalidException("otp invalid!");
            } else if (ret == Code.OTP_EXPIRED) {
                throw new OtpExpiredException("otp expired!");
            }
        }
    }
}
