package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 居住狀況
 * 
 * @author Franky
 */
public enum LiveType implements Encodable {
    世居("Y"),
    自住("N");

    private LiveType(String code) {
        this.code = code;
    }

    private String code;

    @Override
    public String getCode() {
        return code;
    }

}
