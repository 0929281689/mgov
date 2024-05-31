package com.tist.bean.api;

import java.io.Serializable;

/**
 * 執行結果
 * 
 * @author Franky
 */
public class Result implements Serializable {

    /**
     * 
     */
    private static final long serialVersionUID = -2104680009539141942L;

    /** 結果代碼 */
    private int code;

    /** 結果描述 */
    private String message;

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
