package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.QuestionnaireOption;
import com.tist.repository.QuestionnaireOptionRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.QuestionnaireOptionService;

@Transactional
@Service("com.tist.service.impl.QuestionnaireOptionServiceImpl")
public class QuestionnaireOptionServiceImpl extends
    CrudServiceImpl<QuestionnaireOption, String> implements QuestionnaireOptionService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    @Resource
    private QuestionnaireOptionRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public QuestionnaireOption fetchAndUpdateBy(QuestionnaireOption source) {

        if (null == source) {
            return null;
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        QuestionnaireOption target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

}
