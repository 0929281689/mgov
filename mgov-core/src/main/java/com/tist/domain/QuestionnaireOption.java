package com.tist.domain;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * 問卷調查選項
 * 
 * @author Franky
 */
@Entity
@Table(name = "questionnaire_option_")
public class QuestionnaireOption extends AbstractEntity {

    private static final long serialVersionUID = -1331396500029316140L;

    /** 選項文字描述 */
    private String label;

    /** 選項對應的分數 */
    private Double score;

    /** 題目 */
    private QuestionnaireTopic topic;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
    @JoinColumn(name = "topic_id_", referencedColumnName = "id_")
    public QuestionnaireTopic getTopic() {
        return topic;
    }

    public void setTopic(QuestionnaireTopic topic) {
        this.topic = topic;
    }

    @Column(name = "label_", length = 1000, nullable = false)
    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    @Column(name = "score_")
    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

}
