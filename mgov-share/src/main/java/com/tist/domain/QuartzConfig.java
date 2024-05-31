package com.tist.domain;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "quartz_config_")
public class QuartzConfig extends AbstractEntity {

    private static final long serialVersionUID = 7791480303533288148L;

    private ReportConfig reportConfig;

    private String eventDay;
    private String startMonth;
    private String startDay;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "report_config_id_")
    public ReportConfig getReportConfig() {
        return reportConfig;
    }

    public void setReportConfig(ReportConfig reportConfig) {
        this.reportConfig = reportConfig;
    }

    @Column(name = "event_day_", length = 10, nullable = false)
    public String getEventDay() {
        return eventDay;
    }

    public void setEventDay(String eventDay) {
        this.eventDay = eventDay;
    }

    @Column(name = "start_month_", length = 10, nullable = false)
    public String getStartMonth() {
        return startMonth;
    }

    public void setStartMonth(String startMonth) {
        this.startMonth = startMonth;
    }

    @Column(name = "start_day_", length = 10, nullable = false)
    public String getStartDay() {
        return startDay;
    }

    public void setStartDay(String startDay) {
        this.startDay = startDay;
    }

}
