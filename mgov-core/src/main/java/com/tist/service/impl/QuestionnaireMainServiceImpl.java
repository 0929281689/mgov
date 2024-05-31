package com.tist.service.impl;

import java.util.Iterator;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.QuestionnaireMain;
import com.tist.domain.QuestionnaireOption;
import com.tist.domain.QuestionnaireTopic;
import com.tist.repository.QuestionnaireMainRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.QuestionnaireMainService;
import com.tist.service.QuestionnaireOptionService;
import com.tist.service.QuestionnaireTopicService;

@Transactional
@Service("com.tist.service.impl.QuestionnaireMainServiceImpl")
public class QuestionnaireMainServiceImpl extends
    CrudServiceImpl<QuestionnaireMain, String> implements QuestionnaireMainService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    @Resource
    private QuestionnaireTopicService questionnaireTopicService;

    @Resource
    private QuestionnaireOptionService questionnaireOptionService;

    @Resource
    private QuestionnaireMainRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public QuestionnaireMain fetchAndUpdateBy(QuestionnaireMain source) {
        if (null == source) {
            return null;
        }

        source.setTopics(questionnaireTopicService.fetchAndUpdateBy(source.getTopics()));
        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        QuestionnaireMain target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public QuestionnaireMain save(QuestionnaireMain source) {
        QuestionnaireMain main = fetchAndUpdateBy(source);
        Iterator<QuestionnaireTopic> topicIterator = main.getTopics().iterator();
        while (topicIterator.hasNext()) {
            QuestionnaireTopic topic = topicIterator.next();
            topic.setMain(main);

            Iterator<QuestionnaireOption> optionIterator = topic.getOptions().iterator();
            while (optionIterator.hasNext()) {
                QuestionnaireOption option = optionIterator.next();
                option.setTopic(topic);
            }
        }
        return repository.save(source);
    }

    @Override
    public QuestionnaireMain update(QuestionnaireMain source) {
        QuestionnaireMain main = fetchAndUpdateBy(source);
        Iterator<QuestionnaireTopic> topicIterator = main.getTopics().iterator();
        while (topicIterator.hasNext()) {
            QuestionnaireTopic topic = topicIterator.next();
            if (topic.isDeleted()) {
                topicIterator.remove();
                questionnaireTopicService.delete(topic);
                continue;
            }
            topic.setMain(main);

            Iterator<QuestionnaireOption> optionIterator = topic.getOptions().iterator();
            while (optionIterator.hasNext()) {
                QuestionnaireOption option = optionIterator.next();
                if (option.isDeleted()) {
                    optionIterator.remove();
                    questionnaireOptionService.delete(option);
                    continue;
                }
                option.setTopic(topic);
            }
        }
        return repository.save(source);
    }

    @Override
    public List<QuestionnaireMain> findActives() {
        return repository.findActives();
    }

}
