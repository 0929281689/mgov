package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 身障手冊換證申請項目
 * 
 * @author Franky
 */
public enum DmAppKind implements Encodable {
    指定期日換證("F"),
    提前申請換證("E");

    private DmAppKind(String code) {
        this.code = code;
    }

    private String code;

    @Override
    public String getCode() {
        return code;
    }

}
