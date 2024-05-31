package com.tist.bean;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppType;
import com.tist.util.DateUtils;

/**
 * 懶人版申請案件
 * 
 * @author Franky
 */
public class LazyAppCase {

    /** 申請日期 */
    private LocalDate appDate;

    /** 申請人姓名 */
    private String appName;

    private String appId;

    /** 業務類別 */
    private AppType appType;

    /** 審核狀況 */
    private AppHelpStatus status;

    private String caseTownName;

    /** 初審結案日 */
    private LocalDate closeDate;

    /** 業務權重 */
    private float kpiTypeWeight = 1f;

    /** 鄉鎮權重 */
    private float kpiTownWeight = 1f;

    /** 滿意度 */
    private float satisfaction;

    /** 辦理天數 */
    private long durationDays;

    public float getKpi() {
        return getKpiTypeWeight() * getKpiTownWeight() * getKpiDurationDaysWeight();
    }

    public float getKpiDurationDaysWeight() {
        long days = getDurationDays();
        if (days >= 1 && days <= 3) {
            return 4f;
        } else if (days >= 4 && days <= 5) {
            return 3f;
        } else if (days >= 6 && days <= 7) {
            return 2f;
        } else if (days >= 8) {
            return 1f;
        }
        return 0;
    }

    public String getAppDateString() {
        return DateUtils.format(appDate);
    }

    public String getCloseDateString() {
        return DateUtils.format(closeDate);
    }

    public String getAppName() {
        return appName;
    }

    public void setAppName(String appName) {
        this.appName = appName;
    }

    public String getAppId() {
        return appId;
    }

    public void setAppId(String appId) {
        this.appId = appId;
    }

    public AppType getAppType() {
        return appType;
    }

    public void setAppType(AppType appType) {
        this.appType = appType;
    }

    public AppHelpStatus getStatus() {
        return status;
    }

    public void setStatus(AppHelpStatus status) {
        this.status = status;
    }

    public String getCaseTownName() {
        return caseTownName;
    }

    public void setCaseTownName(String caseTownName) {
        this.caseTownName = caseTownName;
    }

    public LocalDate getAppDate() {
        return appDate;
    }

    public void setAppDate(LocalDate appDate) {
        this.appDate = appDate;
    }

    public LocalDate getCloseDate() {
        return closeDate;
    }

    public void setCloseDate(LocalDate closeDate) {
        this.closeDate = closeDate;
    }

    public float getKpiTypeWeight() {
        return kpiTypeWeight;
    }

    public void setKpiTypeWeight(float kpiTypeWeight) {
        this.kpiTypeWeight = kpiTypeWeight;
    }

    public float getKpiTownWeight() {
        return kpiTownWeight;
    }

    public void setKpiTownWeight(float kpiTownWeight) {
        this.kpiTownWeight = kpiTownWeight;
    }

    public float getSatisfaction() {
        return satisfaction;
    }

    public void setSatisfaction(float satisfaction) {
        this.satisfaction = satisfaction;
    }

    public long getDurationDays() {
        if (durationDays == 0 && appDate != null && closeDate != null) {
            durationDays = ChronoUnit.DAYS.between(appDate, closeDate);
        }
        return durationDays;
    }

    public void setDurationDays(long durationDays) {
        this.durationDays = durationDays;
    }

}
