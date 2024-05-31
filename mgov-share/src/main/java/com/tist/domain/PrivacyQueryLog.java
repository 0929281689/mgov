package com.tist.domain;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "privacy_query_log_")
public class PrivacyQueryLog extends AbstractEntity {

    private static final long serialVersionUID = 3592633046641956510L;

    /** 隱私資料類型 */
    private PrivacyType type;

    /** 查調人員 */
    private User asker;

    /** 查詢原因 */
    private SysConfig reason;

    /** 查詢條件 */
    private String search;

    /** ip位址 */
    private String remoteIp;

    @Column(name = "type_", length = 30)
    public PrivacyType getType() {
        return type;
    }

    public void setType(PrivacyType type) {
        this.type = type;
    }

    @ManyToOne
    @JoinColumn(name = "asker_id_")
    public User getAsker() {
        return asker;
    }

    public void setAsker(User asker) {
        this.asker = asker;
    }

    @ManyToOne
    @JoinColumn(name = "reason_id_")
    public SysConfig getReason() {
        return reason;
    }

    public void setReason(SysConfig reason) {
        this.reason = reason;
    }

    @Column(name = "search_")
    public String getSearch() {
        return search;
    }

    public void setSearch(String search) {
        this.search = search;
    }

    @Column(name = "remote_ip_")
    public String getRemoteIp() {
        return remoteIp;
    }

    public void setRemoteIp(String remoteIp) {
        this.remoteIp = remoteIp;
    }

}
