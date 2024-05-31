package com.tist.security.otp;

import org.springframework.security.core.AuthenticationException;

/**
 * OTP 過期
 * 
 * @author Franky
 */
public class OtpExpiredException extends AuthenticationException {

    private static final long serialVersionUID = -770416138947291821L;

    public OtpExpiredException(String msg) {
        super(msg);
    }

}
