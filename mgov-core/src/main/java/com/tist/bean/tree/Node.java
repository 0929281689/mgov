package com.tist.bean.tree;

import java.io.Serializable;

import org.apache.commons.lang3.StringUtils;

/**
 * 紀錄Tree Node資訊
 * 
 * @author Franky
 *
 */
public class Node implements Serializable {

    private static final long serialVersionUID = -3463044352204236935L;
    public static final String ROOT_ID = "root";

    private String id;
    private String parent;
    private String text;
    private String icon;
    private NodeState state;
    private int left;
    private int right;

    /**
     * 預設都是空字串
     */
    public Node() {
        this("", "", "", "");
    }

    /**
     * 處理單純的階層關係時使用
     * 
     * @param id
     * @param parent
     */
    public Node(String id, String parent) {
        this(id, parent, "", "");
    }

    /**
     * 需要紀錄完整的樹狀資訊時使用
     * 
     * @param id
     * @param parent
     * @param text
     * @param icon
     */
    public Node(String id, String parent, String text, String icon) {
        setId(id);
        setParent(parent);
        setText(text);
        setIcon(icon);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getParent() {
        return parent;
    }

    public void setParent(String parent) {
        if (StringUtils.isEmpty(parent)) {
            this.parent = ROOT_ID;
        } else {
            this.parent = parent;

        }
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        if (!StringUtils.isEmpty(icon)) {
            if (StringUtils.startsWith(icon, "fa fa-")) {
                this.icon = icon;
            } else {
                this.icon = "fa fa-" + icon;
            }
        }
    }

    public NodeState getState() {
        if (null == state) {
            state = new NodeState();
        }
        return state;
    }

    public void setState(NodeState state) {
        this.state = state;
    }

    public int getLeft() {
        return left;
    }

    public void setLeft(int left) {
        this.left = left;
    }

    public int getRight() {
        return right;
    }

    public void setRight(int right) {
        this.right = right;
    }

}
