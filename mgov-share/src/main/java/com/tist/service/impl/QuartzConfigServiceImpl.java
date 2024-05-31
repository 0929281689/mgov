package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.QuartzConfig;
import com.tist.repository.QuartzConfigRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.QuartzConfigService;

@Transactional
@Service("com.tist.service.impl.QuartzConfigServiceImpl")
public class QuartzConfigServiceImpl extends CrudServiceImpl<QuartzConfig, String>
    implements QuartzConfigService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "reportConfig" };

    @Resource
    private QuartzConfigRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public QuartzConfig fetchAndUpdateBy(QuartzConfig source) {

        if (null == source) {
            return null;
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }
        QuartzConfig target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

}
