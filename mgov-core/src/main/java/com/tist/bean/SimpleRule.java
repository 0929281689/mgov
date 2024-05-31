package com.tist.bean;

import org.apache.commons.lang3.StringUtils;

/**
 * 提供給Spring Security使用，override equals與hashCode是因為後續需要過濾重複的內容
 * 
 * @author Franky
 *
 */
public class SimpleRule {

    private String role;
    private String urlPattern;

    /**
     * 主要是提供給JPQL NEW使用
     * 
     * @param role
     *            角色
     * @param urlPattern
     *            網址規則
     */
    public SimpleRule(String role, String urlPattern) {
        this.role = role;
        this.urlPattern = urlPattern;
    }

    @Override
    public boolean equals(Object obj) {
        boolean result = false;
        if (null != obj && obj instanceof SimpleRule) {
            SimpleRule target = (SimpleRule) obj;
            result = StringUtils.equals(role, target.getRole())
                && StringUtils.equals(urlPattern, target.getUrlPattern());
        }

        return result;
    }

    @Override
    public int hashCode() {
        int hashCode = 0;
        if (role != null) {
            hashCode += role.hashCode();
        }
        if (urlPattern != null) {
            hashCode += urlPattern.hashCode();
        }
        return hashCode;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getUrlPattern() {
        return urlPattern;
    }

    public void setUrlPattern(String urlPattern) {
        this.urlPattern = urlPattern;
    }

}
