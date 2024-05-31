package com.tist.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

import javax.persistence.CascadeType;
import javax.persistence.CollectionTable;
import javax.persistence.Column;
import javax.persistence.ElementCollection;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;

@Entity
@Table(name = "report_config_")
public class ReportConfig extends AbstractEntity {

    private static final long serialVersionUID = 8357320373241500198L;

    private String name;
    private String subject;
    private Set<String> receivers = new TreeSet<>();
    private List<QuartzConfig> quartzConfigs = new ArrayList<>();

    @Column(name = "name_")
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Column(name = "subject_")
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @ElementCollection
    @CollectionTable(
        name = "report_config_receiver_",
        joinColumns = @JoinColumn(name = "report_config_id_"))
    @Column(name = "receiver_")
    public Set<String> getReceivers() {
        return receivers;
    }

    public void setReceivers(Set<String> receivers) {
        this.receivers = receivers;
    }

    @OneToMany(mappedBy = "reportConfig", cascade = CascadeType.ALL)
    public List<QuartzConfig> getQuartzConfigs() {
        return quartzConfigs;
    }

    public void setQuartzConfigs(List<QuartzConfig> quartzConfigs) {
        this.quartzConfigs = quartzConfigs;
    }

}
