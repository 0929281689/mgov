package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 單位類型
 * 
 * @author Franky
 */
public enum DepartmentType implements Encodable {

    中央("0"), 縣市("1"), 鄉鎮區("2"), 社區據點("3"), 長青學苑("4"), 老人福利中心("5"), 其他("99");

    private String code;

    private DepartmentType(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return code;
    }
}
