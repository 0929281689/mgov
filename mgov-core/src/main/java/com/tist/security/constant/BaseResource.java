package com.tist.security.constant;

/**
 * Base Resource
 * 
 * @author MJQ
 */
public enum BaseResource {

    ADMIN_HOME("/admin/home");

    private String url;

    public String getUrl() {
        return url;
    }

    private BaseResource(String url) {
        this.url = url;
    }

}