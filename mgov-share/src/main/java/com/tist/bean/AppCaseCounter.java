package com.tist.bean;

/**
 * 統計7大類的案件結案率
 * 
 * @author Franky<franky@tist.com.tw>
 */
public class AppCaseCounter {

    /** 標題 */
    private String title;

    /** 未結數量 */
    private int running;

    /** 結案數量 */
    private int closed;

    /** 滿意度總得分. */
    private float totalSatisfactionScope;

    /** 績效指標總分 */

    private float totalKpi;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * 結案率
     * 
     * @return
     */
    public int getClosedRate() {
        float rate = (float) closed / (float) getTotal();
        return (int) (rate * 100f);
    }

    /**
     * 統計一筆案件
     * 
     * @param appCase
     */
    public void addAppCase(LazyAppCase appCase) {
        if (appCase.getCloseDate() != null) {
            addClosed(1);
            addKpi(appCase.getKpi());
        } else {
            addRunning(1);
        }
        addSatisfactionScope(appCase.getSatisfaction());
    }

    public void addRunning(int numbers) {
        running += numbers;
    }

    public void addClosed(int numbers) {
        closed += numbers;
    }

    public void addKpi(float kpi) {
        totalKpi += kpi;
    }

    public void addSatisfactionScope(float scope) {
        totalSatisfactionScope += scope;
    }

    public int getAverageSatisfactionScope() {
        int avgScope = 0;
        int total = getTotal();
        if (total > 0) {
            avgScope = (int) (totalSatisfactionScope / total);
        }
        return avgScope;
    }

    public int getTotal() {
        return running + closed;
    }

    public int getRunning() {
        return running;
    }

    public void setRunning(int running) {
        this.running = running;
    }

    public int getClosed() {
        return closed;
    }

    public void setClosed(int closed) {
        this.closed = closed;
    }

    public float getTotalSatisfactionScope() {
        return totalSatisfactionScope;
    }

    public void setTotalSatisfactionScope(float totalSatisfactionScope) {
        this.totalSatisfactionScope = totalSatisfactionScope;
    }

    public float getTotalKpi() {
        return totalKpi;
    }

    public void setTotalKpi(float totalKpi) {
        this.totalKpi = totalKpi;
    }

}
