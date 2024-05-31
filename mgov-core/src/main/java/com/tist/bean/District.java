package com.tist.bean;

/**
 * 紀錄行政區域代碼，用來資料傳遞使用，例如AJAX JSON，正常來說應該使用CountryCode，但是他規劃有階層關係透過Jackson轉換容易無窮迴圈
 * 
 * @author Franky
 *
 */
public class District {

    /** 縣市代碼 */
    private String cityCode;

    /** 縣市名稱 */
    private String cityName;

    /** 鄉鎮代碼 */
    private String townCode;

    /** 鄉鎮名稱 */
    private String townName;

    /** 鄉鎮郵遞區號 */
    private String townZip;

    /** 村里代碼 */
    private String villageCode;

    /** 村里名稱 */
    private String villageName;
    private int sort;

    public String getCityCode() {
        return cityCode;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getTownCode() {
        return townCode;
    }

    public void setTownCode(String townCode) {
        this.townCode = townCode;
    }

    public String getTownName() {
        return townName;
    }

    public void setTownName(String townName) {
        this.townName = townName;
    }

    public String getTownZip() {
        return townZip;
    }

    public void setTownZip(String townZip) {
        this.townZip = townZip;
    }

    public String getVillageCode() {
        return villageCode;
    }

    public void setVillageCode(String villageCode) {
        this.villageCode = villageCode;
    }

    public String getVillageName() {
        return villageName;
    }

    public void setVillageName(String villageName) {
        this.villageName = villageName;
    }

    public int getSort() {
        return sort;
    }

    public void setSort(int sort) {
        this.sort = sort;
    }

}
