package com.tist.util;

import java.io.Serializable;

import org.apache.commons.lang3.StringUtils;

import com.tist.domain.User;

/**
 * 協助判斷權限
 * 
 * @author Franky
 */
public class AuthorityHelper implements Serializable {

    private static final long serialVersionUID = -1126066509399872158L;

    private User user;

    /**
     * 
     * @param user
     *            使用者
     */
    public AuthorityHelper(User user) {
        this.user = user;
    }

    /**
     * 是否為管理者
     * 
     * @return
     */
    public boolean isManager() {
        return isManager(user);
    }

    /**
     * 是否為管理者
     * 
     * @param user
     * @return
     */
    public boolean isManager(User user) {
        return user.getRoles().stream()
            .filter(role -> StringUtils.equalsIgnoreCase("admin", role.getNo()))
            .count() > 0L;
    }

    /**
     * 取的單位左側最低數值
     * 
     * @return
     */
    public Integer getDepartmentLeft() {
        if (isManager()) {
            return 0;
        } else {
            return user.getDepartment().getLeft();
        }
    }

    /**
     * 取得單位右側最高數值
     * 
     * @return
     */
    public Integer getDepartmentRight() {
        if (isManager()) {
            return Integer.MAX_VALUE;
        } else {
            return user.getDepartment().getRight();
        }
    }

}
