package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "reservation_reminder_")
public class ReservationReminder extends AbstractEntity {

    private static final long serialVersionUID = -5257192163767188451L;

    /** 預約申辦類型 */
    private SysConfig appType;

    /** 受派辦理天數上限 */
    private Integer maxResponseDays;

    /** 辦理天數上限 */
    private Integer maxApplyDays;

    /** 是否啟用稽催 */
    private Boolean enableNotify;

    /** 逾期前幾天通知 */
    private Integer preNotifyDays;

    /** 到期通知 */
    private Boolean expiredNotify;

    /** 是否逾期後每天通知 */
    private Boolean angryNotify;

    @ManyToOne
    @JoinColumn(name = "app_type_id_", unique = true)
    public SysConfig getAppType() {
        return appType;
    }

    public void setAppType(SysConfig appType) {
        this.appType = appType;
    }

    @Column(name = "max_response_days_")
    public Integer getMaxResponseDays() {
        return maxResponseDays;
    }

    public void setMaxResponseDays(Integer maxResponseDays) {
        this.maxResponseDays = maxResponseDays;
    }

    @Column(name = "max_apply_days_")
    public Integer getMaxApplyDays() {
        return maxApplyDays;
    }

    public void setMaxApplyDays(Integer maxApplyDays) {
        this.maxApplyDays = maxApplyDays;
    }

    @Column(name = "enable_notify_")
    public Boolean getEnableNotify() {
        return enableNotify;
    }

    public void setEnableNotify(Boolean enableNotify) {
        this.enableNotify = enableNotify;
    }

    @Column(name = "pre_notify_days_")
    public Integer getPreNotifyDays() {
        return preNotifyDays;
    }

    public void setPreNotifyDays(Integer preNotifyDays) {
        this.preNotifyDays = preNotifyDays;
    }

    @Column(name = "expired_notify_")
    public Boolean getExpiredNotify() {
        return expiredNotify;
    }

    public void setExpiredNotify(Boolean expiredNotify) {
        this.expiredNotify = expiredNotify;
    }

    @Column(name = "angry_notify_")
    public Boolean getAngryNotify() {
        return angryNotify;
    }

    public void setAngryNotify(Boolean angryNotify) {
        this.angryNotify = angryNotify;
    }

}
