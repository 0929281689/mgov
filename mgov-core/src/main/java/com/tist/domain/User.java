package com.tist.domain;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.DiscriminatorColumn;
import javax.persistence.DiscriminatorType;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.Inheritance;
import javax.persistence.InheritanceType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.NamedAttributeNode;
import javax.persistence.NamedEntityGraph;
import javax.persistence.NamedEntityGraphs;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Email;
import org.hibernate.validator.constraints.NotEmpty;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * 使用者資料
 * 
 * @author Franky
 */
@Entity
@Table(name = "user_")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(
    name = "type_",
    discriminatorType = DiscriminatorType.STRING,
    length = 20)
@DiscriminatorValue("user")
@NamedEntityGraphs({
    @NamedEntityGraph(
        name = "with-department-roles",
        attributeNodes = {
            @NamedAttributeNode("department"),
            @NamedAttributeNode("roles") }) })
public class User extends AbstractEntity {

    private static final long serialVersionUID = -7660438179454711484L;

    /** 使用者帳號 */
    private String userId;

    /** 使用者所屬單位 */
    private Department department;

    /** 姓名 */
    private String name;

    /** 密碼 */
    private String password;

    /** 確認密碼 */
    private String passwordConfirm;

    /** 電子信箱 */
    private String email;

    /** 手機號碼 */
    private String mobile;

    /** 角色 */
    private Set<Role> roles;

    private List<String> roleIds;

    @Pattern(regexp = "[\\w\\d]+")
    @Size(min = 1, max = 16)
    @NotEmpty
    @Column(name = "user_id_", length = 32, unique = true, nullable = false)
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    @ManyToOne
    @JoinColumn(name = "depart_id_")
    public Department getDepartment() {
        return department;
    }

    public void setDepartment(Department department) {
        this.department = department;
    }

    @NotEmpty
    @Column(name = "name_", nullable = false)
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @JsonIgnore
    @Column(name = "password_")
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    @Transient
    public String getPasswordConfirm() {
        return passwordConfirm;
    }

    public void setPasswordConfirm(String passwordConfirm) {
        this.passwordConfirm = passwordConfirm;
    }

    @Email
    @Column(name = "email_")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Column(name = "mobile_")
    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    @JsonIgnore
    @ManyToMany
    @JoinTable(
        name = "user_role_",
        joinColumns = @JoinColumn(name = "user_id_"),
        inverseJoinColumns = @JoinColumn(name = "role_id_"),
        uniqueConstraints = @UniqueConstraint(columnNames = { "user_id_", "role_id_" }))
    public Set<Role> getRoles() {
        if (null == roles) {
            roles = new HashSet<>();
        }
        return roles;
    }

    public void setRoles(Set<Role> roles) {
        this.roles = roles;
    }

    @Transient
    public List<String> getRoleIds() {
        if (null == roleIds) {
            roleIds = getRoles().stream().map(Role::getId).collect(Collectors.toList());
        }
        return roleIds;
    }

    public void setRoleIds(List<String> roleIds) {
        this.roleIds = roleIds;
    }

}