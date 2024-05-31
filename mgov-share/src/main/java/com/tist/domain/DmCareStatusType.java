package com.tist.domain;

import com.tist.util.Encodable;

/**
 * 照顧負荷狀況
 * 
 * @author Franky
 */
public enum DmCareStatusType implements Encodable {

    家中尚有其他45歲以上身心障礙者("1"),
    家中尚有其他45歲以下身心障礙者("2"),
    家中尚有65歲以上老人_非身心障礙者("3"),
    家中無其他身心障礙者("4");

    private DmCareStatusType(String code) {
        this.code = code;
    }

    private String code;

    @Override
    public String getCode() {
        return code;
    }

}
