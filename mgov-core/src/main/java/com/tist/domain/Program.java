package com.tist.domain;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * 功能選單
 * 
 * @author Franky
 */
@Entity
@Table(name = "program_")
public class Program extends AbstractEntity {

    private static final long serialVersionUID = 7003881426530646755L;

    /** Font Awesome圖示 */
    private String icon;

    /** 名稱 */
    private String name;

    /** 網址 url pattern or full url */
    private String url;

    /**
     * MVC Controller full class
     * name，url或者controller二選一，可透過url指定任意網址，如果指定controller則url使用controller對應的網址
     */
    private String controller;

    private List<String> actions;

    /** 上層選單 */
    private Program parent;

    /** 下層選單 */
    private List<Program> children;

    /** 存取權限 */
    private List<AccessRule> rules;

    @Column(name = "icon_")
    public String getIcon() {
        return icon;
    }

    public void setIcon(String icon) {
        this.icon = icon;
    }

    @Column(name = "name_", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "url_")
    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Column(name = "controller_")
    public String getController() {
        return controller;
    }

    public void setController(String controller) {
        this.controller = controller;
    }

    @ManyToOne
    @JoinColumn(name = "parent_id_")
    public Program getParent() {
        return parent;
    }

    public void setParent(Program parent) {
        this.parent = parent;
    }

    @JsonIgnore
    @OrderBy("sort ASC")
    @OneToMany(mappedBy = "parent", orphanRemoval = true)
    public List<Program> getChildren() {
        return children;
    }

    public void setChildren(List<Program> children) {
        this.children = children;
    }

    @ElementCollection
    @CollectionTable(
        name = "program_action_",
        joinColumns = @JoinColumn(name = "program_id_"),
        uniqueConstraints = @UniqueConstraint(columnNames = { "program_id_", "action_" }))
    @Column(name = "action_")
    public List<String> getActions() {
        if (null == actions) {
            actions = new ArrayList<>();
        }
        return actions;
    }

    public void setActions(List<String> actions) {
        this.actions = actions;
    }

    @JsonIgnore
    @OneToMany(mappedBy = "program", fetch = FetchType.LAZY)
    public List<AccessRule> getRules() {
        return rules;
    }

    public void setRules(List<AccessRule> rules) {
        this.rules = rules;
    }

}
