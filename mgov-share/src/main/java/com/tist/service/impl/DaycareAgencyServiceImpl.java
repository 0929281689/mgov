package com.tist.service.impl;

import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.constant.MainConfig;
import com.tist.domain.DaycareAgency;
import com.tist.repository.DaycareAgencyRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.DaycareAgencyService;
import com.tist.service.SysConfigService;
import com.tist.util.BeanTool;

@Transactional
@Service("com.tist.service.impl.DaycareAgencyServiceImpl")
public class DaycareAgencyServiceImpl extends CrudServiceImpl<DaycareAgency, String>
    implements DaycareAgencyService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    @Resource
    private DaycareAgencyRepository repository;

    @Resource
    private SysConfigService sysConfigService;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public DaycareAgency fetchAndUpdateBy(DaycareAgency source) {
        if (null == source) {
            return null;
        }

        if (!BeanTool.isEmpty(source, "type.id")) {
            source.setType(sysConfigService.findOne(source.getType().getId()));
        } else {
            source.setType(null);
        }
        if (!BeanTool.isEmpty(source, "property.id")) {
            source.setProperty(sysConfigService.findOne(source.getProperty().getId()));
        } else {
            source.setProperty(null);
        }

        if (!StringUtils.isEmpty(source.getTypeNo())) {
            source.setType(
                sysConfigService.findOneByParentNoAndNo(
                    MainConfig.SOCS_H3_ORGTYPE,
                    source.getTypeNo()));
        }

        if (!StringUtils.isEmpty(source.getPropertyNo())) {
            source.setProperty(
                sysConfigService.findOneByParentNoAndNo(
                    MainConfig.SOCS_H3_ORGPROPTY,
                    source.getPropertyNo()));
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        DaycareAgency target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public Map<String, String> findAllMap() {
        return repository.findAll().stream()
            .collect(Collectors.toMap(DaycareAgency::getId, DaycareAgency::getName));
    }

}
