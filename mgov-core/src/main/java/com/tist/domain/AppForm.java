package com.tist.domain;

import java.time.LocalDate;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.Table;

import org.hibernate.validator.constraints.NotEmpty;

/**
 * 具備審核性質的Entity 基本型態
 * 
 * @author Franky
 *
 */
@Entity
@Table(name = "app_form_")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(
    name = "type_",
    discriminatorType = DiscriminatorType.STRING,
    length = 20)
@DiscriminatorValue("p")
public class AppForm extends CountableEntity {

    private static final long serialVersionUID = 918473456358207276L;

    /** 審查狀態 */
    private AppStatus status;

    /** 主旨 */
    private String title;

    /** 發佈起始日期 */
    private LocalDate startDate;

    /** 發佈結束日期 */
    private LocalDate stopDate;

    /** 內容 */
    private String detail;

    /** 相關連結名稱 */
    private String linkName;

    /** 相關連結網址 */
    private String linkUrl;

    @Column(name = "status_")
    public AppStatus getStatus() {
        return status;
    }

    public void setStatus(AppStatus status) {
        this.status = status;
    }

    @NotEmpty
    @Column(name = "title_", nullable = false)
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Column(name = "start_date_", nullable = false)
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

    @Column(name = "detail_", length = 4000)
    public String getDetail() {
        return detail;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    @Column(name = "link_name_")
    public String getLinkName() {
        return linkName;
    }

    public void setLinkName(String linkName) {
        this.linkName = linkName;
    }

    @Column(name = "link_url_")
    public String getLinkUrl() {
        return linkUrl;
    }

    public void setLinkUrl(String linkUrl) {
        this.linkUrl = linkUrl;
    }
}
