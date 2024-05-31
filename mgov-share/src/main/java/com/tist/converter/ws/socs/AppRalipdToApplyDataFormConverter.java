package com.tist.converter.ws.socs;

import java.util.HashMap;
import java.util.Map;

import org.springframework.core.convert.converter.Converter;

import com.tist.domain.AppRalipd;
import com.tist.domain.Gender;
import com.tist.util.BeanTool;
import com.tist.util.DateUtils;
import com.tist.ws.socs.ApplyDataForm;

/**
 * 將AppRalipd 轉換成ApplyDataForm
 * 
 * @author Franky
 */
public class AppRalipdToApplyDataFormConverter
    implements Converter<AppRalipd, ApplyDataForm> {

    /** 可直接複製的屬性 */
    private static final Map<String, String> PROPERTIES = new HashMap<>();
    static {
        PROPERTIES.put("item.no", "item");
        PROPERTIES.put("appPerson.personId", "idNo");
        PROPERTIES.put("appPerson.name", "cname");
        PROPERTIES.put("cripType.no", "cripType");
        PROPERTIES.put("cripLevel.code", "cripLevel");
        PROPERTIES.put("reidentYm", "reidentYm");
        PROPERTIES.put("appPerson.tel1", "tel1");
        PROPERTIES.put("appPerson.tel2", "tel2");
        PROPERTIES.put("appPerson.mobile1", "mobile1");
        PROPERTIES.put("appPerson.zapCity.code", "zapCity");
        PROPERTIES.put("appPerson.zapTown.code", "zapTown");
        PROPERTIES.put("appPerson.zapTown.zip", "zapZip");
        PROPERTIES.put("appPerson.zapVill.code", "zapVill");
        PROPERTIES.put("appPerson.zapLin", "zapLin");
        PROPERTIES.put("appPerson.zapAddr", "zapAddr");
        PROPERTIES.put("appPerson.conCity.code", "conCity");
        PROPERTIES.put("appPerson.conTown.code", "conTown");
        PROPERTIES.put("appPerson.conTown.zip", "conZip");
        PROPERTIES.put("appPerson.conVill.code", "conVill");
        PROPERTIES.put("appPerson.conLin", "conLin");
        PROPERTIES.put("appPerson.conAddr", "conAddr");
        PROPERTIES.put("leaseCity.code", "leeaseCity");
        PROPERTIES.put("leaseTown.code", "leeaseTown");
        PROPERTIES.put("leaseTown.zip", "leeaseZip");
        PROPERTIES.put("leaseVill.code", "leeaseVill");
        PROPERTIES.put("leaseLin", "leeaseLin");
        PROPERTIES.put("leaseAddr", "leeaseAddr");
        PROPERTIES.put("deputyId", "idCode");
        PROPERTIES.put("deputyName", "idName");
        PROPERTIES.put("deputyRel.no", "idRel");
        PROPERTIES.put("deputyTel", "idTel");
        PROPERTIES.put("drawBankno", "drawBankno");
        PROPERTIES.put("drawAcctno", "drawAcctno");
        PROPERTIES.put("drawName", "drawName");
        PROPERTIES.put("drawId", "drawId");
        PROPERTIES.put("memo", "memo");
    }

    @Override
    public ApplyDataForm convert(AppRalipd source) {
        ApplyDataForm form = new ApplyDataForm();
        BeanTool.copyBeanProperties(source, form, PROPERTIES);

        // 申請人是否同受補助人
        form.setHelped("Y");
        form.setSocType("A511");
        form.setNation("1");
        form.setPosition("01");
        form.setBeforeYn("N");
        form.setTelYn("Y");
        form.setAborigine("N");
        // 同意個資使用
        form.setAgreeYn("Y");

        form.setAppDate(DateUtils.format(source.getAppDate(), DateUtils.EEEMMDD));
        String sex = (Gender.男 == source.getAppPerson().getGender()) ? "1" : "2";
        form.setSex(sex);
        form.setBirthday(
            DateUtils.format(
                BeanTool.getProperty(source, "appPerson.birthday"),
                DateUtils.EEEMMDD));
        form.setApplyTimes(String.valueOf(source.getApplyTimes()));
        form.setIdentDate(DateUtils.format(source.getIdentDate(), DateUtils.EEEMMDD));

        String lived = (Boolean.TRUE.equals(source.getLived())) ? "Y" : "N";
        form.setLived(lived);
        form.setAppYear(String.valueOf(source.getAppYear()));

        form.setLeaseEdate(
            DateUtils.format(source.getLeaseExpireDate(), DateUtils.EEEMMDD));
        form.setLeaseArea(String.valueOf(source.getArea()));
        form.setLeaseMny(String.valueOf(source.getMonthlyRent()));
        form.setAsstMny(String.valueOf(source.getOtherGrant()));
        String otherHouse = (Boolean.TRUE.equals(source.getOtherHouse())) ? "Y" : "N";
        form.setOtherHouse(otherHouse);
        return form;
    }

}
