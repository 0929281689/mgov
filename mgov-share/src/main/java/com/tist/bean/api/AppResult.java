package com.tist.bean.api;

/**
 * 申請結果
 * 
 * @author Franky
 */
public class AppResult extends Result {

    private static final long serialVersionUID = -2008359718352593898L;

    /** 申請案號 */
    private String appNo;

    public String getAppNo() {
        return appNo;
    }

    public void setAppNo(String appNo) {
        this.appNo = appNo;
    }

}
