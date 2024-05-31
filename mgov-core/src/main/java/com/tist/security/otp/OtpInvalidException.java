package com.tist.security.otp;

import org.springframework.security.core.AuthenticationException;

/**
 * OTP 不合法
 * 
 * @author Franky
 */
public class OtpInvalidException extends AuthenticationException {

    private static final long serialVersionUID = 8146594739530950086L;

    public OtpInvalidException(String msg) {
        super(msg);
    }

}
