package com.tist.domain;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.NamedAttributeNode;
import javax.persistence.NamedEntityGraph;
import javax.persistence.NamedEntityGraphs;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * 公務員基本檔
 * 
 * @author Franky
 */
@Entity
@DiscriminatorValue("public_servant")
@Table(name = "public_servant_")
@PrimaryKeyJoinColumn(name = "id_")
@NamedEntityGraphs({
    @NamedEntityGraph(
        name = "with-department-roles-adminAreas",
        attributeNodes = {
            @NamedAttributeNode("department"),
            @NamedAttributeNode("roles"),
            @NamedAttributeNode("adminAreas") }) })
public class PublicServant extends User {

    private static final long serialVersionUID = 2033009149277076952L;

    /** 整合View用的，adminAreas如果要bind CountryCode.id會有問題 */
    private List<String> adminAreaIds;

    /** 負責行政區 */
    private Set<CountryCode> adminAreas;

    /** e關懷帳號 */
    private String ecareId;

    /** e關懷密碼 */
    private String ecarePassword;

    /** 偽 One Time Password */
    private String otp;

    /** OTP的建立時間 */
    private LocalDateTime otpCreateTime;

    @Transient
    public List<String> getAdminAreaIds() {
        if (null == adminAreaIds) {
            adminAreaIds = getAdminAreas().stream().map(CountryCode::getId)
                .collect(Collectors.toList());
        }
        return adminAreaIds;
    }

    @ManyToMany
    @JoinTable(
        name = "public_servant_admin_area_",
        joinColumns = { @JoinColumn(name = "public_servant_id_") },
        inverseJoinColumns = { @JoinColumn(name = "area_id_") },
        uniqueConstraints = @UniqueConstraint(columnNames = { "public_servant_id_", "area_id_" }))
    public Set<CountryCode> getAdminAreas() {
        if (null == adminAreas) {
            adminAreas = new HashSet<>();
        }
        return adminAreas;
    }

    @Column(name = "ecare_id_")
    public String getEcareId() {
        return ecareId;
    }

    @Column(name = "ecare_password_")
    public String getEcarePassword() {
        return ecarePassword;
    }

    @JsonIgnore
    @Column(name = "otp_")
    public String getOtp() {
        return otp;
    }

    @JsonIgnore
    @Column(name = "otp_create_time_")
    public LocalDateTime getOtpCreateTime() {
        return otpCreateTime;
    }

    public void setAdminAreaIds(List<String> adminAreaIds) {
        this.adminAreaIds = adminAreaIds;
    }

    public void setAdminAreas(Set<CountryCode> adminAreas) {
        this.adminAreas = adminAreas;
    }

    public void setEcareId(String ecareId) {
        this.ecareId = ecareId;
    }

    public void setEcarePassword(String ecarePassword) {
        this.ecarePassword = ecarePassword;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public void setOtpCreateTime(LocalDateTime otpCreateTime) {
        this.otpCreateTime = otpCreateTime;
    }
}
