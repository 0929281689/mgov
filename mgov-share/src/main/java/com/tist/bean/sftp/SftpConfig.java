package com.tist.bean.sftp;

/**
 * SFTP 設定
 * 
 * @author Franky
 */
public class SftpConfig {

    /** 帳號 */
    private String username;

    /** 密碼 */
    private String password;

    /** 位址 */
    private String host;

    /** 埠號 */
    private int port;

    /** 存取路徑 */
    private String path;

    /** 檔名過濾 */
    private String filter;

    /**
     * 編碼
     */
    private String charset;

    public SftpConfig() {
        port = 22;
        filter = "*.txt";
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public String getFilter() {
        return filter;
    }

    public void setFilter(String filter) {
        this.filter = filter;
    }

    public String getCharset() {
        return charset;
    }

    public void setCharset(String charset) {
        this.charset = charset;
    }

}
