package com.tist.converter.ws.icf;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.core.convert.converter.Converter;

import com.tist.domain.AppDm;
import com.tist.domain.DmCareStatusType;
import com.tist.domain.Gender;
import com.tist.domain.SysConfig;
import com.tist.util.BeanTool;
import com.tist.util.DateUtils;
import com.tist.util.Encodable;
import com.tist.ws.icf.AppDc;

public class AppDmToAppDcConverter implements Converter<AppDm, AppDc> {
    /** 可直接複製的屬性 */
    private static final Map<String, String> PROPERTIES = new HashMap<>();
    static {
        PROPERTIES.put("notice.city.code", "cityNo");
        PROPERTIES.put("notice.idNo", "idNo");
        PROPERTIES.put("notice.frequency", "frequency");
        PROPERTIES.put("caseCity.code", "locCity");
        PROPERTIES.put("caseTown.code", "locTown");
        PROPERTIES.put("appPerson.name", "cname");
        PROPERTIES.put("appPerson.nateCode.no", "nation");
        PROPERTIES.put("appPerson.zapTown.zip", "zapZip");
        PROPERTIES.put("appPerson.zapCity.code", "zapCity");
        PROPERTIES.put("appPerson.zapTown.code", "zapTown");
        PROPERTIES.put("appPerson.zapVill.code", "zapVill");
        PROPERTIES.put("appPerson.zapLin", "zapLin");
        PROPERTIES.put("appPerson.zapAddr", "zapRoad");
        PROPERTIES.put("appPerson.conTown.zip", "livZip");
        PROPERTIES.put("appPerson.conCity.code", "livCity");
        PROPERTIES.put("appPerson.conTown.code", "livTown");
        PROPERTIES.put("appPerson.conVill.code", "livVill");
        PROPERTIES.put("appPerson.conLin", "livLin");
        PROPERTIES.put("appPerson.conAddr", "livRoad");
        PROPERTIES.put("paperTown.zip", "paperZip");
        PROPERTIES.put("paperCity.code", "paperCity");
        PROPERTIES.put("paperTown.code", "paperTown");
        PROPERTIES.put("paperVill.code", "paperVill");
        PROPERTIES.put("paperLin", "paperLin");
        PROPERTIES.put("paperAddr", "paperRoad");
        PROPERTIES.put("paperMemo", "paperMemo");
        PROPERTIES.put("appPerson.tel1", "telHome");
        PROPERTIES.put("appPerson.tel2", "telOffice");
        PROPERTIES.put("appPerson.mobile1", "mobile");
        PROPERTIES.put("appPerson.mobile2", "faxno");
        PROPERTIES.put("appPerson.email", "email");
        PROPERTIES.put("appPerson.eduLevel.no", "eduLevel");
        PROPERTIES.put("jobKind.no", "jobKind");
        PROPERTIES.put("liveSituation.no", "liveStatus");
        PROPERTIES.put("familyEconstat.no", "familyEconstat");
        PROPERTIES.put("contCname", "contCname");
        PROPERTIES.put("contRel.no", "contRel");
        PROPERTIES.put("contTitle", "contrelTitle");
        PROPERTIES.put("contRelOther", "contrelOther");
        PROPERTIES.put("contTel", "contTel");
        PROPERTIES.put("contMobile", "contMobile");
        PROPERTIES.put("contAddr", "contAddr");
        PROPERTIES.put("careCname", "careCname");
        PROPERTIES.put("careRel.no", "careRel");
        PROPERTIES.put("careTitle", "carerelTitle");
        PROPERTIES.put("careRelOther", "carerelOther");
        PROPERTIES.put("careTel", "careTel");
        PROPERTIES.put("careMobile", "careMobile");
        PROPERTIES.put("careAddr", "careAddr");
        PROPERTIES.put("cripType.no", "cripType");
        PROPERTIES.put("cripLevel.code", "cripLevel");
        PROPERTIES.put("lastHosp", "lastHosp");
        PROPERTIES.put("asseSite.no", "asseSite");
        PROPERTIES.put("commMode.no", "commMode");
        PROPERTIES.put("cmodeOther", "cmodeOther");
        PROPERTIES.put("cripReason.no", "cripReason");
        PROPERTIES.put("cripYear", "cripYear");
        PROPERTIES.put("noNeed.no", "noNeed");
        PROPERTIES.put("memo", "memo");
        PROPERTIES.put("createUserId", "agentId");
    }

    @Override
    public AppDc convert(AppDm source) {
        AppDc target = new AppDc();
        BeanTool.copyBeanProperties(source, target, PROPERTIES);
        String gender = (source.getAppPerson().getGender() == Gender.男) ? "1" : "2";
        target.setSex(gender);
        String aborigine = (Boolean.TRUE.equals(source.getAppPerson().getAborigine()))
            ? "Y" : "N";
        target.setAborigine(aborigine);
        target.setBirthday(
            DateUtils.format(source.getAppPerson().getBirthday(), DateUtils.EEEMMDD));

        Map<DmCareStatusType, Integer> csNumbers = source.getCareStatusNumbers();
        target.setCareStatus(
            csNumbers.keySet().stream().map(Encodable::getCode).collect(
                Collectors.joining(",")));
        if (csNumbers.containsKey(DmCareStatusType.家中尚有其他45歲以上身心障礙者)) {
            target.setCareStatusOth(
                csNumbers.get(DmCareStatusType.家中尚有其他45歲以上身心障礙者).toString());
        }
        if (csNumbers.containsKey(DmCareStatusType.家中尚有其他45歲以下身心障礙者)) {
            target.setCareStatusOth2(
                csNumbers.get(DmCareStatusType.家中尚有其他45歲以下身心障礙者).toString());
        }
        if (csNumbers.containsKey(DmCareStatusType.家中尚有65歲以上老人_非身心障礙者)) {
            target.setCareStatusOth3(
                csNumbers.get(DmCareStatusType.家中尚有65歲以上老人_非身心障礙者).toString());
        }

        if (source.getContGender() != null) {
            target.setContSex((Gender.男 == source.getContGender()) ? "1" : "2");
        }
        if (source.getContBirthday() != null) {
            target.setContBirthday(
                DateUtils.format(source.getContBirthday(), DateUtils.EEEMMDD));
        }

        if (source.getCareGender() != null) {
            target.setCareSex((Gender.男 == source.getCareGender()) ? "1" : "2");
        }
        if (source.getCareBirthday() != null) {
            target.setCareBirthday(
                DateUtils.format(source.getCareBirthday(), DateUtils.EEEMMDD));
        }
        target.setCarerelOther(source.getCareRelOther());

        if (source.getIdentDate() != null) {
            target
                .setIdentDate(DateUtils.format(source.getIdentDate(), DateUtils.EEEMMDD));
        }
        if (source.getInitialDate() != null) {
            target.setInitialDate(
                DateUtils.format(source.getInitialDate(), DateUtils.EEEMMDD));
        }

        target.setCheckStage(
            (Boolean.TRUE.equals(source.getRequireWelfareSerivce())) ? "Y" : "N");
        target.setWelfareNeed(
            source.getMainWelfareServices().stream().map(SysConfig::getNo).collect(
                Collectors.joining(",")));
        target.setWelfareEcon(
            source.getSubWelfareServices().stream().map(SysConfig::getNo).collect(
                Collectors.joining(",")));

        target.setAgentDate(DateUtils.format(source.getAppDate(), DateUtils.EEEMMDD));

        return target;
    }

}
