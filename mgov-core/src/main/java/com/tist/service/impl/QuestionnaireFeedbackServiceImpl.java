package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.QuestionnaireAnswer;
import com.tist.domain.QuestionnaireFeedback;
import com.tist.repository.QuestionnaireFeedbackRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.QuestionnaireAnswerService;
import com.tist.service.QuestionnaireFeedbackService;
import com.tist.service.QuestionnaireMainService;
import com.tist.util.BeanTool;

@Transactional
@Service("com.tist.service.impl.QuestionnaireFeedbackServiceImpl")
public class QuestionnaireFeedbackServiceImpl
    extends CrudServiceImpl<QuestionnaireFeedback, String>
    implements QuestionnaireFeedbackService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    @Resource
    private QuestionnaireMainService questionnaireMainService;

    @Resource
    private QuestionnaireAnswerService questionnaireAnswerService;

    @Resource
    private QuestionnaireFeedbackRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public QuestionnaireFeedback fetchAndUpdateBy(QuestionnaireFeedback source) {
        if (null == source) {
            return null;
        }
        BeanTool.mergeEntityTypeFields(source, questionnaireMainService, "main");

        source
            .setAnswers(questionnaireAnswerService.fetchAndUpdateBy(source.getAnswers()));

        for (QuestionnaireAnswer answer : source.getAnswers()) {
            answer.setFeedback(source);
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }
        QuestionnaireFeedback target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

}
