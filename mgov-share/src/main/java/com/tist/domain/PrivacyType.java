package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 隱私資料類型
 * 
 * @author Franky
 */
public enum PrivacyType implements Encodable {
    已領福利("welfare"),
    戶政資料("household");

    private String code;

    private PrivacyType(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return code;
    }

}
