package com.tist.domain;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * 問卷調查題目
 * 
 * @author Franky
 * 
 */
@Entity
@Table(name = "questionnaire_topic_")
public class QuestionnaireTopic extends AbstractEntity {

    private static final long serialVersionUID = -3937875348457873398L;

    /** 題目名稱 */
    private String title;

    /** 是否允許備註 */
    private Boolean enableMemo;

    /** 選項 */
    private List<QuestionnaireOption> options;

    /** 問卷主檔 */
    private QuestionnaireMain main;

    /**
     * 選項類型
     * <ul>
     * <li>0:複選(checkbox)</li>
     * <li>1:單選(radio)</li>
     * <li>2:下拉(select)</li>
     * </ul>
     */
    private Integer type;

    @JsonIgnore
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "main_id_", referencedColumnName = "id_")
    public QuestionnaireMain getMain() {
        return main;
    }

    public void setMain(QuestionnaireMain main) {
        this.main = main;
    }

    @Column(name = "title_", length = 1000, nullable = false)
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Column(name = "enable_memo_")
    public Boolean getEnableMemo() {
        return enableMemo;
    }

    public void setEnableMemo(Boolean enableMemo) {
        this.enableMemo = enableMemo;
    }

    @OneToMany(mappedBy = "topic", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    public List<QuestionnaireOption> getOptions() {
        if (null == options) {
            options = new ArrayList<>();
        }
        return options;
    }

    @Transient
    public Map<String, String> getOptionMap() {
        Map<String, String> map = new LinkedHashMap<>();
        for (QuestionnaireOption option : getOptions()) {
            map.put(option.getId(), option.getLabel());
        }
        return map;
    }

    public void setOptions(List<QuestionnaireOption> options) {
        this.options = options;
    }

    @Column(name = "type_")
    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

}
