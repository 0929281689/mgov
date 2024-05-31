package com.tist.converter.welfare;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.convert.converter.Converter;

import com.tist.bean.Address;
import com.tist.bean.welfare.SocsWelfare;
import com.tist.constant.MainConfig;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.CountryCode;
import com.tist.domain.CripLevelType;
import com.tist.domain.Gender;
import com.tist.domain.SysConfig;
import com.tist.domain.WelfareRecord;
import com.tist.service.CountryCodeService;
import com.tist.service.SysConfigService;
import com.tist.util.DateUtils;
import com.tist.util.SpringUtils;

public class SocsWelfareToWelfareRecordConverter
    implements Converter<SocsWelfare, WelfareRecord> {

    @Override
    public WelfareRecord convert(SocsWelfare source) {
        final CountryCodeService countryCodeService = SpringUtils
            .getBean(CountryCodeService.class);
        final SysConfigService sysConfigService = SpringUtils
            .getBean(SysConfigService.class);

        WelfareRecord target = new WelfareRecord();
        AppHelpPerson person = new AppHelpPerson();
        target.setAppPerson(person);
        target.setAppNo(source.getAppNo());
        CountryCode village = countryCodeService.findVillageByCode(source.getVillNo());
        if (village != null) {
            person.setZapVill(village);
            person.setZapTown(village.getParent());
            person.setZapCity(village.getParent().getParent());
        }
        person.setPersonId(source.getIdNo());
        person.setName(source.getCname());
        target.setAppDate(DateUtils.parseLocalDate(source.getAppDate()));
        Address zapAddress = countryCodeService.parseAddress(source.getZapAddr());
        Address conAddress = countryCodeService.parseAddress(source.getConAddr());
        person.setZapAddr(zapAddress.getRoad());
        if (!StringUtils.isEmpty(conAddress.getCityCode())) {
            person
                .setConCity(countryCodeService.findOne("code", conAddress.getCityCode()));
        }
        if (!StringUtils.isEmpty(conAddress.getTownCode())) {
            person
                .setConTown(countryCodeService.findOne("code", conAddress.getTownCode()));
        }
        person.setConAddr(conAddress.getRoad());
        person.setTel1(source.getTel());
        person.setMobile1(source.getMobile());
        person.setBirthday(DateUtils.parseLocalDate(source.getBirthday()));
        person.setGender(Gender.findGender(source.getSex()));

        if (!StringUtils.isEmpty(source.getIdent())) {
            String[] identNos = StringUtils.split(source.getIdent(), "、");
            List<SysConfig> idents = sysConfigService
                .findAllByParentNoAndKeywords(MainConfig.IDENT, Arrays.asList(identNos));
            if (!idents.isEmpty()) {
                target.setIdents(idents);
            }
        }

        if (!StringUtils.isEmpty(source.getJobCode())) {
            SysConfig jobCode = sysConfigService
                .findOneByParentNoAndNo(MainConfig.SWIS_Z1_JOB, source.getJobCode());
            target.setJobCode(jobCode);
        }
        target.setJobDesc(source.getJobDesc());
        if (!StringUtils.isEmpty(source.getEdu())) {
            SysConfig edu = sysConfigService
                .findOneByParentNoAndNo(MainConfig.SWIS_Z1_EDU, source.getJobCode());
            person.setEduLevel(edu);
        }
        target.setNote(source.getMemo());
        if (!StringUtils.isEmpty(source.getSocType())) {
            SysConfig socType = sysConfigService
                .findOneByParentNoAndNo(MainConfig.SOCS_A8_SOCTYPE, source.getSocType());
            target.setSocType(socType);
        }

        if (!StringUtils.isEmpty(source.getCripType())) {
            SysConfig cripType = sysConfigService.findOneByParentNoAndNo(
                MainConfig.GRDS3_B1_CRIPTYPE,
                source.getCripType());
            target.setCripType(cripType);
        }

        if (!StringUtils.isEmpty(source.getCripLevel())) {
            target.setCripLevel(CripLevelType.findCripLevel(source.getCripLevel()));
        }

        target.setStartYm(source.getStartYm());
        target.setUntilYm(source.getUntilYm());
        target.setGrantMny(source.getGrantMny());

        if (!StringUtils.isEmpty(source.getLowType())) {
            SysConfig lowType = sysConfigService
                .findOneByParentNoAndNo(MainConfig.SWIS_Z1_LOWTYPE, source.getLowType());
            if (null == lowType) {
                lowType = sysConfigService.findOneByParentNoAndNo(
                    MainConfig.SOCS_H3_HELPRATE,
                    source.getLowType());
            }
            target.setLowType(lowType);
        }

        return target;
    }

}
