package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 行動裝置APP類型
 * 
 * @author Franky
 * 
 */
public enum MobileAppType implements Encodable {
    android,
    ios,
    wp;

    @Override
    public String getCode() {
        return this.toString();
    }

}
