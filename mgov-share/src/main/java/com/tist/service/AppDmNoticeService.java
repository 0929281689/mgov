package com.tist.service;

import com.tist.domain.AppDmNotice;
import com.tist.domain.CountryCode;

public interface AppDmNoticeService extends CrudService<AppDmNotice, String> {

    AppDmNotice findByCityAndFrequencyAndIdNo(
        CountryCode city,
        String frequency,
        String idNo);

    AppDmNotice findByCityCodeAndFrequencyAndIdNo(
        String cityCode,
        String frequency,
        String idNo);

}
