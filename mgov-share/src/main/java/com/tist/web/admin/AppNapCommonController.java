package com.tist.web.admin;

import java.util.Map;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Value;

import com.tist.annotation.EncodableResource;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppNap;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.Gender;
import com.tist.service.AppHelpService;
import com.tist.service.AppNapService;
import com.tist.service.CountryCodeService;

public class AppNapCommonController extends ProcessController<AppNapService, AppNap> {

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private AppNapService appNapService;

    @Resource
    private CountryCodeService countryCodeService;

    @EncodableResource(Gender.class)
    private Map<String, Gender> genders;

    @Value("${mgov.city-code}")
    private String cityCode;

    /**
     * 重要！繼承ProcessController者都需要此設定
     */
    @PostConstruct
    public void init() {
        setService(appNapService);
    }

    @Override
    protected AppNap prepareDefault() {
        CountryCode city = countryCodeService.findOne("code", cityCode);
        AppNap main = new AppNap();
        main.setAppNo(appHelpService.getNextAppNoByType(AppType.國民年金所得未達一定標準保費減免));
        main.setStatus(AppHelpStatus.申請);
        AppHelpPerson person = new AppHelpPerson();
        main.setAppPerson(person);
        person.setGender(Gender.男);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);
        return main;
    }
}