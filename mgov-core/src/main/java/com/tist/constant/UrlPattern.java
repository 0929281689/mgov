package com.tist.constant;

/**
 * 常用的RequestMapping url pattern
 * 
 * @author Franky
 */
public class UrlPattern {

    /** 登入 */
    public static final String LOGIN = "login";

    /** 預設 */
    public static final String EMPTY = "";

    /** 預設 */
    public static final String INDEX = "index";

    /** 顯示細節 */
    public static final String DETAIL = "detail";

    /** 新增,顯示新增畫面 */
    public static final String ADD = "add";

    /** 儲存,進行資料新增 */
    public static final String SAVE = "add";

    /** 編輯，顯示編輯畫面 */
    public static final String EDIT = "update/{id}";

    /** 更新，進行資料更新 */
    public static final String UPDATE = "update";

    /** 刪除，進行資料刪除 */
    public static final String DELETE = "delete/{id}";

    /** 匯出資料 */
    public static final String EXPORT = "export";

    /** 查詢 */
    public static final String QUERY = "query";

    /** 取得單筆資料 */
    public static final String GET = "get/{id}";

    /** 更名 */
    public static final String RENAME = "rename";

    /** 移動 */
    public static final String MOVE = "move";

    /** 顯示權限 */
    public static final String SHOW_RULE = "rule/{id}";

    /** 儲存權限 */
    public static final String RULE = "rule";

    /** 匯入 */
    public static final String IMPORT = "import";

    /** 整合登入 */
    public static final String SSO = "sso/{key}";

    /** 申請表 */
    public static final String REPORT = "report/{id}";

    /** Email 通知 */
    public static final String EMAIL = "email";

    /** 列表 */
    public static final String LIST = "list";

    private UrlPattern() {
    }
}
