package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.ReservationReminder;
import com.tist.repository.ReservationReminderRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.ReservationReminderService;
import com.tist.service.SysConfigService;
import com.tist.util.BeanTool;

@Transactional
@Service("com.tist.service.impl.ReservationReminderServiceImpl")
public class ReservationReminderServiceImpl extends
    CrudServiceImpl<ReservationReminder, String> implements ReservationReminderService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    @Resource
    private ReservationReminderRepository repository;

    @Resource
    private SysConfigService sysConfigService;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public ReservationReminder fetchAndUpdateBy(ReservationReminder source) {
        if (source == null) {
            return null;
        }

        BeanTool.mergeEntityTypeFields(source, sysConfigService, "appType");

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        ReservationReminder target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

}
