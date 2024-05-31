package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.QuestionnaireTopic;
import com.tist.repository.QuestionnaireTopicRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.QuestionnaireOptionService;
import com.tist.service.QuestionnaireTopicService;

@Transactional
@Service
public class QuestionnaireTopicServiceImpl extends
    CrudServiceImpl<QuestionnaireTopic, String> implements QuestionnaireTopicService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "main",
        "createUserId",
        "createTime" };

    @Resource
    private QuestionnaireOptionService questionnaireOptionService;

    @Resource
    private QuestionnaireTopicRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public QuestionnaireTopic fetchAndUpdateBy(QuestionnaireTopic source) {
        if (null == source) {
            return null;
        }

        source
            .setOptions(questionnaireOptionService.fetchAndUpdateBy(source.getOptions()));
        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        QuestionnaireTopic target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

}
