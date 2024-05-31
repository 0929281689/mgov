package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.AppDmNotice;
import com.tist.domain.CountryCode;
import com.tist.repository.AppDmNoticeRepository;
import com.tist.service.AppDmNoticeService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.PublicServantService;
import com.tist.util.BeanTool;

@Transactional
@Service("com.tist.service.impl.AppDmNoticeServiceImpl")
public class AppDmNoticeServiceImpl extends CrudServiceImpl<AppDmNotice, String>
    implements AppDmNoticeService {

    @Resource
    private AppDmNoticeRepository repository;

    @Resource
    private PublicServantService publicServantService;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public AppDmNotice fetchAndUpdateBy(AppDmNotice source) {
        if (null == source) {
            return null;
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        if (source.getAssignUser() != null) {
            source.setAssignUser(
                publicServantService
                    .findOne(BeanTool.getPropertyString(source, "assignUser.id")));
        }
        AppDmNotice target = findOne(source.getId());
        BeanTool.copyBeanNotNullProperties(source, target);
        return target;
    }

    @Override
    public AppDmNotice findByCityAndFrequencyAndIdNo(
        CountryCode city,
        String frequency,
        String idNo) {
        return repository.findByCityAndFrequencyAndIdNo(city, frequency, idNo);
    }

    @Override
    public AppDmNotice findByCityCodeAndFrequencyAndIdNo(
        String cityCode,
        String frequency,
        String idNo) {
        return repository.findByCityCodeAndFrequencyAndIdNo(cityCode, frequency, idNo);
    }

}
