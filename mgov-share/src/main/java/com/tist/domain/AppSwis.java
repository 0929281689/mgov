package com.tist.domain;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.persistence.Column;
import javax.persistence.DiscriminatorValue;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.PrimaryKeyJoinColumn;
import javax.persistence.Table;
import javax.persistence.Transient;
import javax.persistence.UniqueConstraint;

/**
 * 特境申請資料檔
 * 
 * @author Franky
 */
@SuppressWarnings("serial")
@Entity
@Table(name = "app_swis_")
@DiscriminatorValue("swis")
@PrimaryKeyJoinColumn(name = "app_help_id_")
public class AppSwis extends AppHelp {

    public AppSwis() {
        setAppType(AppType.特境家庭生活扶助);
    }

    /** 案件年度 */
    private String caseYear;

    /** 扶助類型 */
    SysConfig swisType;

    /** 扶助事由 */
    private List<SysConfig> helpReasons;

    private List<String> helpReasonsIds = Collections.emptyList();

    /** 扶助事由其他說明 */
    private String helpMemo;

    /**
     * 案件年度
     * 
     * @return
     */
    @Column(name = "case_year_", length = 3)
    public String getCaseYear() {
        return caseYear;
    }

    public void setCaseYear(String caseYear) {
        this.caseYear = caseYear;
    }

    /** 居住情形 */
    @ManyToOne(fetch = FetchType.LAZY, optional = true)
    @JoinColumn(name = "swis_type_id_")
    public SysConfig getSwisType() {
        return swisType;
    }

    public void setSwisType(SysConfig swisType) {
        this.swisType = swisType;
    }

    /** 扶助事由 */
    @ManyToMany
    @JoinTable(
        name = "app_swis_helpreasons_sys_config_",
        joinColumns = { @JoinColumn(name = "app_swis_id_") },
        inverseJoinColumns = { @JoinColumn(name = "sys_config_id_") },
        uniqueConstraints = @UniqueConstraint(columnNames = { "app_swis_id_", "sys_config_id_" }))
    public List<SysConfig> getHelpReasons() {
        return helpReasons;
    }

    @Transient
    public List<String> getHelpReasonsIds() {
        if (Objects.isNull(helpReasonsIds)) {
            helpReasonsIds = getHelpReasons().stream().map(SysConfig::getId)
                .collect(Collectors.toList());
        }
        return helpReasonsIds;
    }

    public void setHelpReasons(List<SysConfig> helpReasons) {
        this.helpReasons = helpReasons;
    }

    /** 扶助事由備註 */
    @Column(name = "help_memo_", length = 255)
    public String getHelpMemo() {
        return helpMemo;
    }

    public void setHelpMemo(String helpMemo) {
        this.helpMemo = helpMemo;
    }

}
