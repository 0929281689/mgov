package com.tist.bean.menu;

import java.util.ArrayList;
import java.util.List;

/**
 * 後台選單
 * 
 * @author Franky
 *
 */
public class Menu extends MenuItem {

    private List<MenuItem> children;

    public List<MenuItem> getChildren() {
        if (null == children) {
            children = new ArrayList<>();
        }
        return children;
    }

    public void setChildren(List<MenuItem> children) {
        this.children = children;
    }

}
