package com.tist.domain;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.EntityListeners;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.Transient;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.annotations.GenericGenerator;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.tist.jpa.listener.BaseLifeCycleListener;

/**
 * 所有Entity的基礎型態
 * 
 * @author Franky
 *
 */
@MappedSuperclass
@EntityListeners(BaseLifeCycleListener.class)
public class AbstractEntity implements Serializable {

    private static final long serialVersionUID = 2698812789010477485L;

    /** 主鍵 */
    private String id;

    /** 建立者帳號 */
    private String createUserId;

    /** 建立時間 */
    private LocalDateTime createTime;

    /** 修改者帳號 */
    private String modifyUserId;

    /** 修改時間 */
    private LocalDateTime modifyTime;

    /** 是否停用 */
    private Boolean disabled;

    /** 備註 */
    private String note;

    /** 排序 */
    private Integer sort;

    /** 是否要刪除 */
    private boolean deleted;

    @Id
    @Column(name = "id_", length = 32, nullable = false)
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid")
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Column(name = "create_user_id_", length = 32)
    public String getCreateUserId() {
        return createUserId;
    }

    public void setCreateUserId(String createUserId) {
        this.createUserId = createUserId;
    }

    @Column(name = "create_time_")
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    @Column(name = "modify_user_id_", length = 32)
    public String getModifyUserId() {
        return modifyUserId;
    }

    public void setModifyUserId(String modifyUserId) {
        this.modifyUserId = modifyUserId;
    }

    @Column(name = "modify_time_")
    public LocalDateTime getModifyTime() {
        return modifyTime;
    }

    public void setModifyTime(LocalDateTime modifyTime) {
        this.modifyTime = modifyTime;
    }

    @Column(name = "disabled_")
    public Boolean getDisabled() {
        return disabled;
    }

    public void setDisabled(Boolean disabled) {
        this.disabled = disabled;
    }

    @Column(name = "note_", length = 4000)
    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    @Column(name = "sort_")
    public Integer getSort() {
        return sort;
    }

    public void setSort(Integer sort) {
        this.sort = sort;
    }

    @JsonIgnore
    @Transient
    public String getDisabledDescription() {
        return Boolean.TRUE.equals(disabled) ? "是" : "否";
    }

    @JsonIgnore
    @Transient
    public boolean isDeleted() {
        return deleted;
    }

    public void setDeleted(boolean deleted) {
        this.deleted = deleted;
    }

    @Override
    public boolean equals(Object obj) {
        boolean result;
        if (obj != null && obj instanceof AbstractEntity) {
            AbstractEntity target = (AbstractEntity) obj;
            result = StringUtils.equals(id, target.getId());
        } else {
            result = super.equals(obj);
        }
        return result;
    }

    @Override
    public int hashCode() {
        int hashCode = super.hashCode();
        if (!StringUtils.isEmpty(id)) {
            hashCode = id.hashCode();
        }
        return hashCode;
    }

}
