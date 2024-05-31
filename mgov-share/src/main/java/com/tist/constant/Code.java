package com.tist.constant;

/**
 * 系統回傳代碼
 * 
 * @author Franky
 */
public interface Code {

    /** 成功 */
    public static final int OK = 0;

    /** 帳號或密碼錯誤 */
    public static final int ACCOUNT_OR_PASSWORD_ERROR = OK + 1;

    /** 未指定帳號或密碼 */
    public static final int ACCOUNT_OR_PASSWORD_NOT_SPECIFIED = OK + 2;

    /** SQL錯誤 */
    public static final int SQL_ERROR = OK + 3;

    /** 非公務帳號無法取得通行碼 */
    public static final int NOT_PUBLIC_SERVANT_ACCOUNT = OK + 4;

    /** 欄位驗證失敗 */
    public static final int BEAN_VALIDATION_FAIL = OK + 5;

    /** 儲存失敗 */
    public static final int SAVE_FAIL = OK + 6;

    /** 不合法的OTP */
    public static final int OTP_INVALID = OK + 7;

    /** OTP 逾期 */
    public static final int OTP_EXPIRED = OK + 8;
}
