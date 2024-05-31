package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 審核狀態
 * 
 * @author Franky
 *
 */
public enum AppStatus implements Encodable {

    待審中("1"), 己通過("2"), 未通過("3");

    private String code;

    private AppStatus(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return code;
    }

}
