package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.tist.domain.PrivacyQueryLog;
import com.tist.repository.PrivacyQueryLogRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.PrivacyQueryLogService;

@Transactional
@Service("com.tist.service.impl.PrivacyQueryLogServiceImpl")
public class PrivacyQueryLogServiceImpl extends CrudServiceImpl<PrivacyQueryLog, String>
    implements PrivacyQueryLogService {

    @Resource
    private PrivacyQueryLogRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public PrivacyQueryLog fetchAndUpdateBy(PrivacyQueryLog source) {
        return source;
    }

}
