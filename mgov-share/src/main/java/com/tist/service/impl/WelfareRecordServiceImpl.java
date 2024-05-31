package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import com.tist.domain.WelfareRecord;
import com.tist.repository.WelfareRecordRepository;
import com.tist.service.AppHelpPersonService;
import com.tist.service.CountryCodeService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.SysConfigService;
import com.tist.service.WelfareRecordService;

@Transactional
@Service("com.tist.service.impl.WelfareRecordServiceImpl")
public class WelfareRecordServiceImpl extends CrudServiceImpl<WelfareRecord, String>
    implements WelfareRecordService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    @Resource
    private WelfareRecordRepository repository;

    @Resource
    private AppHelpPersonService appHelpPersonService;

    @Resource
    private SysConfigService sysConfigService;

    @Resource
    private CountryCodeService countryCodeService;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public WelfareRecord fetchAndUpdateBy(WelfareRecord source) {
        if (null == source) {
            return null;
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        WelfareRecord target = findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public boolean appNoExists(String appNo) {
        WelfareRecord probe = new WelfareRecord();
        probe.setAppNo(appNo);
        return repository.exists(Example.of(probe));
    }

}
