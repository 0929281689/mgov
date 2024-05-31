package com.tist.security.otp;

import java.io.Serializable;

import javax.servlet.http.HttpServletRequest;

/**
 * 認證時取得OTP
 * 
 * @author Franky
 */
public class OtpAuthenticationDetails implements Serializable {

    private static final long serialVersionUID = -5845084198820910041L;

    private String otp;

    public OtpAuthenticationDetails(HttpServletRequest req) {
        otp = req.getParameter("otp");
    }

    public String getOtp() {
        return otp;
    }
}
