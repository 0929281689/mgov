package com.tist.domain;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MapKeyColumn;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

/**
 * 存取規則
 * 
 * @author Franky
 */
@Entity
@Table(name = "access_rule_")
public class AccessRule extends AbstractEntity {

    /**
     * 
     */
    private static final long serialVersionUID = 2164622241624834611L;

    /** 角色 */
    private Role role;

    /** 選單 */
    private Program program;

    /** 功能 */
    private Map<String, Boolean> actions;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id_")
    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "program_id_")
    public Program getProgram() {
        return program;
    }

    public void setProgram(Program program) {
        this.program = program;
    }

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "access_rule_action_",
        joinColumns = @JoinColumn(name = "access_rule_id_"),
        uniqueConstraints = @UniqueConstraint(columnNames = { "access_rule_id_", "action_" }))
    @MapKeyColumn(name = "action_")
    @Column(name = "enable_")
    public Map<String, Boolean> getActions() {
        if (null == actions) {
            actions = new ConcurrentHashMap<>();
        }
        return actions;
    }

    public void setActions(Map<String, Boolean> actions) {
        this.actions = actions;
    }

}
