package com.tist.bean.menu;

/**
 * 後台選單功能
 * 
 * @author Franky
 */
public class MenuItem {

    /** 文字 */
    private String label;

    /** 網址 */
    private String url;

    /** 圖示 */
    private String icon;

    /** 是否選取 */
    private boolean selected;

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

}
