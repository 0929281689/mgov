package com.tist.domain;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.validator.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;

/**
 * 系統設定
 * 
 * @author Franky
 */
@Entity
@Table(name = "sys_config_")
public class SysConfig extends AbstractEntity {

    private static final long serialVersionUID = 813252045974749229L;

    private String no;
    private String name;
    private SysConfig parent;

    private List<SysConfig> children;

    @NotEmpty
    @Column(name = "no_", nullable = false)
    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    @NotEmpty
    @Column(name = "name_", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @ManyToOne
    @JoinColumn(name = "parent_id_")
    @JsonBackReference
    public SysConfig getParent() {
        return parent;
    }

    public void setParent(SysConfig parent) {
        this.parent = parent;
    }

    @OneToMany(mappedBy = "parent")
    @JsonManagedReference
    public List<SysConfig> getChildren() {
        if (null == children) {
            children = new ArrayList<>();
        }
        return children;
    }

    public void setChildren(List<SysConfig> children) {
        this.children = children;
    }

}
