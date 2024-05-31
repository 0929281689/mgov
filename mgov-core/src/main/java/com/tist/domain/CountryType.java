package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 行政區類型
 * 
 * @author Franky
 */
public enum CountryType implements Encodable {

    縣市("city"), 鄉鎮區("town"), 村里("village");

    private String code;

    private CountryType(String code) {
        this.code = code;
    }

    @Override
    public String getCode() {
        return code;
    }

}
