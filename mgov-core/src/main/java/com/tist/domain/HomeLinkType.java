package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 前台連結類型
 * 
 * @author Franky
 *
 */
public enum HomeLinkType implements Encodable {

    輪播("1"), 相關連結("2");

    private String code;

    private HomeLinkType(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return code;
    }

}
