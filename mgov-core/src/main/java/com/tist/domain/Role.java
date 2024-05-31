package com.tist.domain;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Index;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OrderBy;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * 角色
 * 
 * @author Franky
 */
@Entity
@Table(
    name = "role_",
    indexes = { @Index(columnList = "left_"), @Index(columnList = "right_") })
public class Role extends AbstractEntity {

    private static final long serialVersionUID = -6540161043564185176L;

    /** 角色編號 */
    private String no;

    /** 角色名稱 */
    private String name;

    /** 上層角色 */
    private Role parent;

    /** 下層角色 */

    private List<Role> children;

    /** 存取權限設定 */
    private List<AccessRule> accessRules;

    private List<User> users;

    /** tree node left number */
    private Integer left;

    /** tree node right number */
    private Integer right;

    @Column(name = "no_", nullable = false, unique = true)
    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    @Column(name = "name_", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @ManyToOne
    @JoinColumn(name = "parent_id_")
    public Role getParent() {
        return parent;
    }

    public void setParent(Role parent) {
        this.parent = parent;
    }

    @JsonIgnore
    @OrderBy("sort ASC")
    @OneToMany(mappedBy = "parent", orphanRemoval = true)
    public List<Role> getChildren() {
        return children;
    }

    public void setChildren(List<Role> children) {
        this.children = children;
    }

    @JsonIgnore
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
    public List<AccessRule> getAccessRules() {
        if (null == accessRules) {
            accessRules = new ArrayList<>();
        }
        return accessRules;
    }

    public void setAccessRules(List<AccessRule> accessRules) {
        this.accessRules = accessRules;
    }

    @JsonIgnore
    @ManyToMany(mappedBy = "roles")
    public List<User> getUsers() {
        return users;
    }

    public void setUsers(List<User> users) {
        this.users = users;
    }

    @Column(name = "left_")
    public Integer getLeft() {
        return left;
    }

    public void setLeft(Integer left) {
        this.left = left;
    }

    @Column(name = "right_")
    public Integer getRight() {
        return right;
    }

    public void setRight(Integer right) {
        this.right = right;
    }

}
