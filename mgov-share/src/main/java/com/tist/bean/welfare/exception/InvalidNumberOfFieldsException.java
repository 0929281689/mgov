package com.tist.bean.welfare.exception;

/**
 * 欄位數量不正常
 * 
 * @author Franky
 */
public class InvalidNumberOfFieldsException extends RuntimeException {

    /**
     * 
     */
    private static final long serialVersionUID = 1754976221288096667L;

    public InvalidNumberOfFieldsException(String message) {
        super(message);
    }

}
