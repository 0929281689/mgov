package com.tist.domain;

import com.tist.util.Encodable;

public enum AppHelpStatus implements Encodable {
    申請("0"), 公所初審中("1"), 公所初審結案("2"), 公所退件("3"), 拋轉("4"), 縣府複審中("5"), 縣府複審結案("6"), 縣府退件("7");

    private String code;

    private AppHelpStatus(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return code;
    }
}
