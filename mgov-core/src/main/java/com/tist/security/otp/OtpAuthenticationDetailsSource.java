package com.tist.security.otp;

import javax.servlet.http.HttpServletRequest;

import org.springframework.security.authentication.AuthenticationDetailsSource;
import org.springframework.stereotype.Component;

/**
 * OtpAuthenticationDetails來源
 * 
 * @author Franky
 */
@Component("com.tist.security.otp.OtpAuthenticationDetailsSource")
public class OtpAuthenticationDetailsSource
    implements AuthenticationDetailsSource<HttpServletRequest, OtpAuthenticationDetails> {

    @Override
    public OtpAuthenticationDetails buildDetails(HttpServletRequest context) {
        return new OtpAuthenticationDetails(context);
    }

}
