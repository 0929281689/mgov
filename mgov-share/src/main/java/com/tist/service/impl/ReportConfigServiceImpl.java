package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.QuartzConfig;
import com.tist.domain.ReportConfig;
import com.tist.repository.ReportConfigRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.QuartzConfigService;
import com.tist.service.ReportConfigService;

@Transactional
@Service("com.tist.service.impl.ReportConfigServiceImpl")
public class ReportConfigServiceImpl extends CrudServiceImpl<ReportConfig, String>
    implements ReportConfigService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    @Resource
    private ReportConfigRepository repository;

    @Resource
    private QuartzConfigService quartzConfigService;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public ReportConfig fetchAndUpdateBy(ReportConfig source) {
        if (null == source) {
            return null;
        }

        source.setQuartzConfigs(
            quartzConfigService.fetchAndUpdateBy(source.getQuartzConfigs()));
        for (QuartzConfig qc : source.getQuartzConfigs()) {
            qc.setReportConfig(source);
        }
        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        ReportConfig target = findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        for (QuartzConfig qc : target.getQuartzConfigs()) {
            qc.setReportConfig(target);
        }
        return target;
    }

}
