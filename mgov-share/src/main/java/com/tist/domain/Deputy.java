package com.tist.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

/**
 * 簡要的請假檔，資料來源是宜蘭計畫處提供的三個資料庫
 * 
 * @author Franky
 */
@Entity
@Table(name = "deputy_")
public class Deputy extends AbstractEntity {

    private static final long serialVersionUID = -7991415317088656982L;

    /** 請假人 */
    private User busyUser;

    /** 職務代理人 */
    private User deputyUser;

    /** 請假開始日期 */
    private LocalDate startDate;

    /** 請假結束日期 */
    private LocalDate stopDate;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "busy_user_id_")
    public User getBusyUser() {
        return busyUser;
    }

    public void setBusyUser(User busyUser) {
        this.busyUser = busyUser;
    }

    @NotNull
    @ManyToOne
    @JoinColumn(name = "deputy_user_id_")
    public User getDeputyUser() {
        return deputyUser;
    }

    public void setDeputyUser(User deputyUser) {
        this.deputyUser = deputyUser;
    }

    @Column(name = "start_date_")
    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Column(name = "stop_date_")
    public LocalDate getStopDate() {
        return stopDate;
    }

    public void setStopDate(LocalDate stopDate) {
        this.stopDate = stopDate;
    }

}
