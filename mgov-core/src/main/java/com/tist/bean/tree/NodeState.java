package com.tist.bean.tree;

import java.io.Serializable;

/**
 * 紀錄Tree Node的狀態
 * 
 * @author Franky
 */
public class NodeState implements Serializable {

    private static final long serialVersionUID = 8256934534940328081L;

    private boolean opened;
    private boolean disabled;
    private boolean selected;

    /**
     * 預設節點展開、啟用、未選取
     */
    public NodeState() {
        this(true, false, false);
    }

    /**
     * 設定節點的狀態
     * 
     * @param opened
     *            是否展開
     * @param disabled
     *            是否停用
     * @param selected
     *            是否選取
     */
    public NodeState(boolean opened, boolean disabled, boolean selected) {
        setOpened(opened);
        setDisabled(disabled);
        setSelected(selected);
    }

    public boolean isOpened() {
        return opened;
    }

    public void setOpened(boolean opened) {
        this.opened = opened;
    }

    public boolean isDisabled() {
        return disabled;
    }

    public void setDisabled(boolean disabled) {
        this.disabled = disabled;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
    }

}
