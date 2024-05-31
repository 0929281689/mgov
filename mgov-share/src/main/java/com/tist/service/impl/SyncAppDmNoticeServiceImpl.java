package com.tist.service.impl;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;

import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.convert.ConversionService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.tist.config.MgovConfig;
import com.tist.domain.AppDmNotice;
import com.tist.domain.CountryCode;
import com.tist.service.AppDmNoticeService;
import com.tist.service.CountryCodeService;
import com.tist.service.SyncAppDmNoticeService;
import com.tist.util.DateUtils;
import com.tist.ws.icf.DcReplaceNotice;
import com.tist.ws.icf.IcfService;
import com.tist.ws.icf.NoticeFilter;
import com.tist.ws.icf.QueryResult;

@Service("com.tist.service.impl.SyncAppDmNoticeServiceImpl")
public class SyncAppDmNoticeServiceImpl implements SyncAppDmNoticeService {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(SyncAppDmNoticeServiceImpl.class);

    @Resource
    private MgovConfig mgovConfig;

    @Resource
    private IcfService icfService;

    @Resource
    private AppDmNoticeService appDmNoticeService;

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private ConversionService conversionService;

    @Scheduled(cron = "0 0 1 * * ?")
    @Override
    public void execute() {

        List<CountryCode> towns = countryCodeService
            .findAll("parent.code", mgovConfig.getCityCode());
        for (CountryCode town : towns) {
            List<CountryCode> villages = countryCodeService.findAll("parent", town);
            for (CountryCode village : villages) {
                NoticeFilter filter = new NoticeFilter();
                filter.setQzapCity(mgovConfig.getCityCode());
                filter.setQzapTown(town.getCode());
                filter.setQzapVill(village.getCode());
                LOGGER.debug("開始同步 " + village.getName() + "身障換證通知清冊");
                syncByFilter(filter);
            }
        }
    }

    @Override
    public void syncByFilter(NoticeFilter filter) {
        LocalDate startDate = LocalDate.now().minusMonths(6).withDayOfMonth(1);
        LocalDate stopDate = LocalDate.now();

        for (LocalDate date = startDate; date
            .isBefore(stopDate); date = date.plusMonths(1)) {
            filter.setQimportDate1(DateUtils.format(date, DateUtils.EEEMMDD));
            filter.setQimportDate2(
                DateUtils.format(
                    date.with(TemporalAdjusters.lastDayOfMonth()),
                    DateUtils.EEEMMDD));

            QueryResult result = icfService.qws1065(filter);
            if (0 == result.getCode()) {
                for (DcReplaceNotice dcNotice : result.getDcNotice()) {
                    try {
                        AppDmNotice notice = conversionService
                            .convert(dcNotice, AppDmNotice.class);
                        appDmNoticeService.save(notice);
                    } catch (Exception e) {
                        LOGGER.error(e.getLocalizedMessage(), e);
                    }
                }
            }
        }
    }

}
