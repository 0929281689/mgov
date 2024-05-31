package com.tist.domain;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 * 問卷調查調查檔
 * 
 * @author Franky
 * 
 */
@Entity
@Table(name = "questionnaire_feedback_")
public class QuestionnaireFeedback extends AbstractEntity {

    private static final long serialVersionUID = -7068044091802933304L;
    private QuestionnaireMain main;
    private List<QuestionnaireAnswer> answers;

    @ManyToOne
    @JoinColumn(name = "main_id_")
    public QuestionnaireMain getMain() {
        return main;
    }

    public void setMain(QuestionnaireMain main) {
        this.main = main;
    }

    @OneToMany(mappedBy = "feedback", cascade = CascadeType.ALL)
    public List<QuestionnaireAnswer> getAnswers() {
        return answers;
    }

    public void setAnswers(List<QuestionnaireAnswer> answers) {
        this.answers = answers;
    }

}
