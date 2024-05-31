package com.tist.web.admin;

import java.util.ArrayList;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Value;

import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppType;
import com.tist.domain.AppUnemployParenting;
import com.tist.domain.CountryCode;
import com.tist.domain.Gender;
import com.tist.service.AppHelpService;
import com.tist.service.AppUnemployParentingService;
import com.tist.service.CountryCodeService;

public class AppUnemployParentingCommonController
    extends ProcessController<AppUnemployParentingService, AppUnemployParenting> {

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private AppUnemployParentingService appUnemployParentingService;

    @Resource
    private CountryCodeService countryCodeService;

    @Value("${mgov.city-code}")
    private String cityCode;

    /**
     * 重要！繼承ProcessController者都需要此設定
     */
    @PostConstruct
    public void init() {
        setService(appUnemployParentingService);
    }

    @Override
    protected AppUnemployParenting prepareDefault() {
        CountryCode city = countryCodeService.findOne("code", cityCode);
        AppUnemployParenting main = new AppUnemployParenting();
        main.setAppNo(appHelpService.getNextAppNoByType(AppType.父母未就業育兒津貼));
        main.setStatus(AppHelpStatus.申請);

        // 申請人
        AppHelpPerson person = new AppHelpPerson();
        main.setAppPerson(person);
        person.setGender(Gender.男);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);

        // 父親
        person = new AppHelpPerson();
        main.setFather(person);
        person.setGender(Gender.男);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);

        // 母親
        person = new AppHelpPerson();
        main.setMother(person);
        person.setGender(Gender.女);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);

        // 小孩
        ArrayList<AppHelpPerson> childrens = new ArrayList<>();
        person = new AppHelpPerson();
        person.setGender(Gender.女);
        person.setZapCity(city);
        person.setConCity(city);
        childrens.add(person);
        main.setChildren(childrens);

        return main;
    }
}