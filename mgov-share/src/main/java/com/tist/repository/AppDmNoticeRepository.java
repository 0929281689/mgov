package com.tist.repository;

import com.tist.domain.AppDmNotice;
import com.tist.domain.CountryCode;

public interface AppDmNoticeRepository extends BaseRepository<AppDmNotice, String> {

    AppDmNotice findByCityAndFrequencyAndIdNo(
        CountryCode city,
        String frequency,
        String idNo);

    AppDmNotice findByCityCodeAndFrequencyAndIdNo(
        String cityCode,
        String frequency,
        String idNo);
}
