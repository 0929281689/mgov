package com.tist.converter.ws.icf;

import org.springframework.core.convert.converter.Converter;

import com.tist.constant.MainConfig;
import com.tist.domain.AppDmNotice;
import com.tist.domain.CripLevelType;
import com.tist.service.AppDmNoticeService;
import com.tist.service.CountryCodeService;
import com.tist.service.SysConfigService;
import com.tist.util.SpringUtils;
import com.tist.ws.icf.DcReplaceNotice;

public class DcReplaceNoticeToAppDmNoticeConverter
    implements Converter<DcReplaceNotice, AppDmNotice> {

    @Override
    public AppDmNotice convert(DcReplaceNotice source) {
        final AppDmNoticeService appDmNoticeService = SpringUtils
            .getBean(AppDmNoticeService.class);
        final CountryCodeService countryCodeService = SpringUtils
            .getBean(CountryCodeService.class);
        final SysConfigService sysConfigService = SpringUtils
            .getBean(SysConfigService.class);

        AppDmNotice target = new AppDmNotice();
        target.setCity(countryCodeService.findOne("code", source.getCityNo()));
        target.setFrequency(source.getFrequency());
        target.setIdNo(source.getIdNo());
        target.setCname(source.getCname());
        target.setCripType(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS3_B1_CRIPTYPE,
                source.getCripType()));
        target.setCripLevel(CripLevelType.findCripLevel(source.getCripLevel()));
        target.setZapAddr(source.getZapAddr());
        target.setConAddr(source.getConAddr());
        target.setTel(source.getTel());
        target.setMobile(source.getMobile());

        AppDmNotice dbSource = appDmNoticeService.findByCityAndFrequencyAndIdNo(
            target.getCity(),
            target.getFrequency(),
            target.getIdNo());
        if (dbSource != null) {
            target.setId(dbSource.getId());
        }
        return target;
    }

}
