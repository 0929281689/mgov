package com.tist.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.validator.constraints.NotEmpty;

/**
 * 問卷調查主檔
 * 
 * @author Franky
 * 
 */
@Entity
@Table(name = "questionnaire_main_")
public class QuestionnaireMain extends AbstractEntity {

    private static final long serialVersionUID = 5310990135129741052L;

    /** 主旨 */
    private String subject;

    /** 題目 */
    private List<QuestionnaireTopic> topics;

    /** 開始日期 */
    private LocalDate startDate;

    /** 結束日期 */
    private LocalDate stopDate;

    @NotEmpty
    @Column(name = "subject_", length = 1000, nullable = false)
    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    @OneToMany(mappedBy = "main", cascade = CascadeType.ALL)
    public List<QuestionnaireTopic> getTopics() {
        if (null == topics) {
            topics = new ArrayList<>();
        }
        return topics;
    }

    public void setTopics(List<QuestionnaireTopic> topics) {
        this.topics = topics;
    }

    @Column(name = "start_date_")
    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    @Column(name = "stop_date_")
    public LocalDate getStopDate() {
        return stopDate;
    }

    public void setStopDate(LocalDate stopDate) {
        this.stopDate = stopDate;
    }

}
