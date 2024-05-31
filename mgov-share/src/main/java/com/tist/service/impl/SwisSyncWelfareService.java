package com.tist.service.impl;

import javax.annotation.Resource;

import org.springframework.core.convert.ConversionService;
import org.springframework.stereotype.Service;

import com.tist.bean.welfare.FieldFixedOrder;
import com.tist.bean.welfare.SwisWelfare;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.WelfareRecord;
import com.tist.service.AppHelpPersonService;
import com.tist.service.WelfareRecordService;
import com.tist.util.BeanTool;

@Service("com.tist.service.impl.SwisSyncWelfareService")
public class SwisSyncWelfareService extends AbstractSyncWelfareService {

    @Resource
    private ConversionService conversionService;

    @Resource
    private WelfareRecordService welfareRecordService;

    @Resource
    private AppHelpPersonService appHelpPersonService;

    @Override
    protected void importLine(String line) {
        SwisWelfare sw = FieldFixedOrder.parse(line, SwisWelfare.class);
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
