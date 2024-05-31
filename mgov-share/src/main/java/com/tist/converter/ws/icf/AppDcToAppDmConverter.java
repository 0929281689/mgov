package com.tist.converter.ws.icf;

import org.apache.commons.lang3.StringUtils;
import org.springframework.core.convert.converter.Converter;

import com.tist.constant.MainConfig;
import com.tist.domain.AppDm;
import com.tist.domain.AppDmNotice;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.CripLevelType;
import com.tist.domain.DmAppKind;
import com.tist.domain.DmCareStatusType;
import com.tist.domain.Gender;
import com.tist.service.AppDmNoticeService;
import com.tist.service.AppHelpPersonService;
import com.tist.service.CountryCodeService;
import com.tist.service.SysConfigService;
import com.tist.util.DateUtils;
import com.tist.util.SpringUtils;
import com.tist.ws.icf.AppDc;

public class AppDcToAppDmConverter implements Converter<AppDc, AppDm> {

    @Override
    public AppDm convert(AppDc source) {
        final AppDmNoticeService appDmNoticeService = SpringUtils
            .getBean(AppDmNoticeService.class);
        final AppHelpPersonService appHelpPersonService = SpringUtils
            .getBean(AppHelpPersonService.class);
        final CountryCodeService countryCodeService = SpringUtils
            .getBean(CountryCodeService.class);
        final SysConfigService sysConfigService = SpringUtils
            .getBean(SysConfigService.class);

        AppDm target = new AppDm();
        target.setStatus(AppHelpStatus.申請);
        target.setAppKind(DmAppKind.指定期日換證);
        AppDmNotice notice = appDmNoticeService.findByCityCodeAndFrequencyAndIdNo(
            source.getCityNo(),
            source.getFrequency(),
            source.getIdNo());
        target.setNotice(notice);

        AppHelpPerson appPerson = appHelpPersonService
            .findOne("personId", source.getIdNo());
        if (null == appPerson) {
            appPerson = new AppHelpPerson();
            appPerson.setPersonId(source.getIdNo());
            appPerson.setName(source.getCname());
            appPerson.setNateCode(
                sysConfigService.findByParentNoAndKeyword(
                    MainConfig.SWIS_Z1_NATION,
                    source.getNation()));
            appPerson.setAborigine(StringUtils.equals("Y", source.getAborigine()));
            appPerson.setBirthday(DateUtils.parseLocalDate(source.getBirthday()));
            appPerson.setZapCity(countryCodeService.findOne("code", source.getZapCity()));
            appPerson.setZapTown(countryCodeService.findOne("code", source.getZapTown()));
            appPerson.setZapVill(countryCodeService.findOne("code", source.getZapVill()));
            appPerson.setZapLin(source.getZapLin());
            appPerson.setZapAddr(source.getZapRoad());

            appPerson.setConCity(countryCodeService.findOne("code", source.getLivCity()));
            appPerson.setConTown(countryCodeService.findOne("code", source.getLivTown()));
            appPerson.setConVill(countryCodeService.findOne("code", source.getLivVill()));
            appPerson.setConLin(source.getLivLin());
            appPerson.setConAddr(source.getLivRoad());
            appPerson.setTel1(source.getTelHome());
            appPerson.setTel2(source.getTelOffice());
            appPerson.setMobile1(source.getMobile());
            appPerson.setMobile2(source.getFaxno());

            appPerson.setEduLevel(
                sysConfigService.findByParentNoAndKeyword(
                    MainConfig.SWIS_Z1_EDU,
                    source.getEduLevel()));
            target.setAppPerson(appPerson);
        }

        target.setCaseCity(countryCodeService.findOne("code", source.getLocCity()));
        target.setCaseTown(countryCodeService.findOne("code", source.getLocTown()));
        target.setPaperCity(countryCodeService.findOne("code", source.getPaperCity()));
        target.setPaperTown(countryCodeService.findOne("code", source.getPaperTown()));
        target.setPaperVill(countryCodeService.findOne("code", source.getPaperVill()));
        target.setPaperLin(source.getPaperLin());
        target.setPaperAddr(source.getPaperRoad());
        target.setJobKind(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS_B1_JOB_KIND,
                source.getJobKind()));
        target.setLiveSituation(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS_B1_LIVE_STATUS,
                source.getLiveStatus()));

        target.setFamilyEconstat(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS3_B1_FAMECONSTAT,
                source.getFamilyEconstat()));

        if (!StringUtils.isEmpty(source.getCareStatusOth())) {
            target.getCareStatusNumbers().put(
                DmCareStatusType.家中尚有其他45歲以上身心障礙者,
                Integer.valueOf(source.getCareStatusOth(), 10));
        }

        if (!StringUtils.isEmpty(source.getCareStatusOth2())) {
            target.getCareStatusNumbers().put(
                DmCareStatusType.家中尚有其他45歲以下身心障礙者,
                Integer.valueOf(source.getCareStatusOth2(), 10));
        }

        if (!StringUtils.isEmpty(source.getCareStatusOth3())) {
            target.getCareStatusNumbers().put(
                DmCareStatusType.家中尚有65歲以上老人_非身心障礙者,
                Integer.valueOf(source.getCareStatusOth3(), 10));
        }

        target.setContCname(source.getContCname());
        target.setContGender(Gender.findGender(source.getContSex()));
        target.setContBirthday(DateUtils.parseLocalDate(source.getContBirthday()));
        target.setContRel(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS3_B1_CONT_REL,
                source.getContRel()));
        target.setContTitle(source.getContrelTitle());
        target.setContRelOther(source.getContrelOther());
        target.setContTel(source.getContTel());
        target.setContMobile(source.getContMobile());
        target.setContAddr(source.getContAddr());

        target.setCareCname(source.getCareCname());
        target.setCareGender(Gender.findGender(source.getCareSex()));
        target.setCareBirthday(DateUtils.parseLocalDate(source.getCareBirthday()));
        target.setCareRel(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS3_B1_CARE_REL,
                source.getCareRel()));
        target.setCareTitle(source.getCarerelTitle());
        target.setCareRelOther(source.getCarerelOther());
        target.setCareTel(source.getCareTel());
        target.setCareMobile(source.getCareMobile());
        target.setCareAddr(source.getCareAddr());

        target.setCripType(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS3_B1_CRIPTYPE,
                source.getCripType()));
        target.setCripLevel(CripLevelType.findCripLevel(source.getCripLevel()));
        target.setIdentDate(DateUtils.parseLocalDate(source.getIdentDate()));
        target.setLastHosp(source.getLastHosp());
        target.setInitialDate(DateUtils.parseLocalDate(source.getInitialDate()));

        target.setAsseSite(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS3_B1_ASSE_SITE,
                source.getAsseSite()));

        target.setCommMode(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS3_B1_COMM_MODE,
                source.getCommMode()));

        target.setCripReason(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS_B1_CRIPREASON,
                source.getCripReason()));

        if (!StringUtils.isEmpty(source.getCripYear())) {
            target.setCripYear(Integer.valueOf(source.getCripYear(), 10));
        }
        target.setRequireWelfareSerivce(StringUtils.equals("Y", source.getCheckStage()));
        target.setNoNeed(
            sysConfigService.findByParentNoAndKeyword(
                MainConfig.GRDS_B1_NO_NEED,
                source.getNoNeed()));
        target.setMainWelfareServices(
            sysConfigService.findAllByParentNoAndKeywords(
                MainConfig.GRDS_B1_WELFARE_NEED,
                source.getWelfareNeed()));

        target.setSubWelfareServices(
            sysConfigService.findAllByParentNoStartWithAndKeywords(
                MainConfig.GRDS_B1_WELFARE_ECON,
                source.getWelfareEcon()));
        return target;
    }

}
