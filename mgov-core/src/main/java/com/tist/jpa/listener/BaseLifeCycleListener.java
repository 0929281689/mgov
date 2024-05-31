package com.tist.jpa.listener;

import java.time.LocalDateTime;

import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;

import com.tist.domain.AbstractEntity;
import com.tist.security.SecurityContext;

/**
 * 透過JPA Entity Life Cycle callback設定通用屬性的預設值
 * 
 * @author Franky
 */
public class BaseLifeCycleListener {

    /**
     * 新增前設定建立時間與修改時間
     * 
     * @param target
     */
    @PrePersist
    public void initCreateTime(AbstractEntity target) {
        target.setCreateTime(LocalDateTime.now());
        target.setModifyTime(LocalDateTime.now());
        target.setCreateUserId(SecurityContext.getUserId());
        target.setModifyUserId(SecurityContext.getUserId());
    }

    /**
     * 修改前設定修改時間
     * 
     * @param target
     */
    @PreUpdate
    public void initModifyTime(AbstractEntity target) {
        target.setModifyTime(LocalDateTime.now());
        target.setModifyUserId(SecurityContext.getUserId());
    }
}
