package com.tist.bean;

/**
 * 儀表版申辦案件統計資訊
 * 
 * @author Franky
 * 
 */
public class AppStatistics {

    /** 服務中案件量 */
    private long processing;

    /** 待結案件量 */
    private long waiting;

    /** 已結案案件量 */
    private long completed;

    /** 退件案件量 */
    private long rejected;

    /** 滿意度統計 */
    private long satisfaction;

    /** 全部案件平均滿意度 */
    private long alltimeAvgSatisfaction;

    public void increaseProcessing(long number) {
        processing += number;
    }

    public void increaseWaiting(long number) {
        waiting += number;
    }

    public void increaseCompleted(long number) {
        completed += number;
    }

    public void increaseRejected(long number) {
        rejected += number;
    }

    public void increaseSatisfaction(long number) {
        satisfaction += number;
    }

    public long getTotal() {
        return processing + waiting + completed + rejected;
    }

    public long getCompleteRatio() {
        return Math.round(((double) completed / (double) getTotal()) * 100);
    }

    public long getAvgSatisfaction() {
        long total = getTotal();
        if (total > 0) {
            return satisfaction / total;
        }
        return 0;
    }

    public long getProcessing() {
        return processing;
    }

    public void setProcessing(long processing) {
        this.processing = processing;
    }

    public long getWaiting() {
        return waiting;
    }

    public void setWaiting(long waiting) {
        this.waiting = waiting;
    }

    public long getCompleted() {
        return completed;
    }

    public void setCompleted(long completed) {
        this.completed = completed;
    }

    public long getRejected() {
        return rejected;
    }

    public void setRejected(long rejected) {
        this.rejected = rejected;
    }

    public long getSatisfaction() {
        return satisfaction;
    }

    public void setSatisfaction(long satisfaction) {
        this.satisfaction = satisfaction;
    }

    public long getAlltimeAvgSatisfaction() {
        return alltimeAvgSatisfaction;
    }

    public void setAlltimeAvgSatisfaction(long alltimeAvgSatisfaction) {
        this.alltimeAvgSatisfaction = alltimeAvgSatisfaction;
    }

}
