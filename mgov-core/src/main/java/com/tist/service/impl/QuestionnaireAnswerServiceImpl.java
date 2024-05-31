package com.tist.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.QuestionnaireAnswer;
import com.tist.domain.QuestionnaireOption;
import com.tist.repository.QuestionnaireAnswerRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.QuestionnaireAnswerService;
import com.tist.service.QuestionnaireOptionService;

@Transactional
@Service("com.tist.service.impl.QuestionnaireAnswerServiceImpl")
public class QuestionnaireAnswerServiceImpl extends
    CrudServiceImpl<QuestionnaireAnswer, String> implements QuestionnaireAnswerService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    @Resource
    private QuestionnaireOptionService questionnaireOptionService;

    @Resource
    private QuestionnaireAnswerRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public QuestionnaireAnswer fetchAndUpdateBy(QuestionnaireAnswer source) {
        if (null == source) {
            return null;
        }

        List<String> ids = source
            .getOptions()
            .stream()
            .map(QuestionnaireOption::getId)
            .collect(Collectors.toList());

        source.setOptions(questionnaireOptionService.findAll(ids));
        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }
        QuestionnaireAnswer target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

}
