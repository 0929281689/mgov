package com.tist.domain;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;

/**
 * 問卷調查填寫答案
 * 
 * @author Franky
 * 
 */
@Entity
@Table(name = "questionnaire_answer_")
public class QuestionnaireAnswer extends AbstractEntity {

    private static final long serialVersionUID = 7833013595811893290L;

    private QuestionnaireFeedback feedback;
    private List<QuestionnaireOption> options;

    @ManyToOne
    @JoinColumn(name = "feedback_id_")
    public QuestionnaireFeedback getFeedback() {
        return feedback;
    }

    public void setFeedback(QuestionnaireFeedback feedback) {
        this.feedback = feedback;
    }

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "questionnaire_answer_option_",
        joinColumns = { @JoinColumn(name = "answer_id_") },
        inverseJoinColumns = { @JoinColumn(name = "option_id_") },
        uniqueConstraints = @UniqueConstraint(
            columnNames = { "answer_id_", "option_id_" }))
    public List<QuestionnaireOption> getOptions() {
        return options;
    }

    public void setOptions(List<QuestionnaireOption> options) {
        this.options = options;
    }

}
