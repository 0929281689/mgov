package com.tist.service.impl;

import javax.annotation.Resource;

import org.springframework.core.convert.ConversionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tist.bean.welfare.FieldFixedOrder;
import com.tist.bean.welfare.SwisParentWelfare;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.WelfareRecord;
import com.tist.service.AppHelpPersonService;
import com.tist.service.WelfareRecordService;
import com.tist.util.BeanTool;

@Service("com.tist.service.impl.SwisParentSyncWelfareService")
public class SwisParentSyncWelfareService extends AbstractSyncWelfareService {

    @Resource
    private ConversionService conversionService;

    @Resource
    private WelfareRecordService welfareRecordService;

    @Resource
    private AppHelpPersonService appHelpPersonService;

    @Transactional
    @Override
    protected void importLine(String line) {
        SwisParentWelfare sw = FieldFixedOrder.parse(line, SwisParentWelfare.class);
        if (sw != null && !welfareRecordService.appNoExists(sw.getAppNo())) {
            WelfareRecord source = conversionService.convert(sw, WelfareRecord.class);
            AppHelpPerson sourcePerson = source.getAppPerson();
            AppHelpPerson appPerson = appHelpPersonService
                .findOne("personId", sourcePerson.getPersonId());
            if (appPerson != null) {
                BeanTool.copyBeanNotNullProperties(sourcePerson, appPerson);
                appPerson = appHelpPersonService.save(appPerson);
            } else {
                appPerson = appHelpPersonService.save(sourcePerson);
            }
            source.setAppPerson(appPerson);
            welfareRecordService.save(source);
        }
    }

}
