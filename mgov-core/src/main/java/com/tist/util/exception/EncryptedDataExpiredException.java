package com.tist.util.exception;

/**
 * 加密資料逾期
 * 
 * @author Franky
 */
public class EncryptedDataExpiredException extends RuntimeException {

    private static final long serialVersionUID = 4639176844306605661L;

    /**
     * 初始時設定錯誤訊息
     * 
     * @param message
     *            錯誤訊息
     */
    public EncryptedDataExpiredException(String message) {
        super(message);
    }

}
