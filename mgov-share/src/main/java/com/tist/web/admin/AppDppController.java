package com.tist.web.admin;

import java.util.Map;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.SysConfigResource;
import com.tist.config.MgovConfig;
import com.tist.constant.MainConfig;
import com.tist.domain.AppDpp;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.CripLevelType;
import com.tist.domain.Gender;
import com.tist.service.AppDppService;
import com.tist.service.AppHelpService;
import com.tist.service.CountryCodeService;

/**
 * 身心障礙停車證申請作業
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.AppDppController")
@RequestMapping("/admin/app-dpp")
public class AppDppController extends ProcessController<AppDppService, AppDpp> {

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private AppDppService appDppService;

    @Resource
    private MgovConfig mgovConfig;

    @SysConfigResource(MainConfig.GRDS3_B1_CRIPTYPE)
    private Map<String, String> cripTypes;

    @EncodableResource(CripLevelType.class)
    private Map<String, CripLevelType> cripLevels;

    @SysConfigResource(MainConfig.CAR_TYPE)
    private Map<String, String> carTypes;

    @SysConfigResource(MainConfig.GRDS_B1_RELATION)
    private Map<String, String> relations;

    @SysConfigResource(MainConfig.SOCS_H5_APPKIND)
    private Map<String, String> appKinds;

    @SysConfigResource(MainConfig.SOCS_H5_DEALKIND)
    private Map<String, String> dealKinds;

    @SysConfigResource(MainConfig.SOCS_H5_GETWAY)
    private Map<String, String> getWays;

    /**
     * 重要！繼承ProcessController者都需要此設定
     */
    @PostConstruct
    public void init() {
        setService(appDppService);
    }

    @Override
    protected AppDpp prepareDefault() {
        CountryCode city = countryCodeService.findOne("code", mgovConfig.getCityCode());
        AppDpp main = new AppDpp();
        main.setAppNo(appHelpService.getNextAppNoByType(AppType.身障停車證));
        main.setStatus(AppHelpStatus.申請);
        AppHelpPerson person = new AppHelpPerson();
        main.setAppPerson(person);
        person.setGender(Gender.男);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);
        main.setCripPerson(person);

        return main;
    }

    @ModelAttribute("cripTypes")
    public Map<String, String> getCripTypes() {
        return cripTypes;
    }

    @ModelAttribute("cripLevels")
    public Map<String, CripLevelType> getCripLevels() {
        return cripLevels;
    }

    @ModelAttribute("carTypes")
    public Map<String, String> getCarTypes() {
        return carTypes;
    }

    @ModelAttribute("relations")
    public Map<String, String> getRelations() {
        return relations;
    }

    @ModelAttribute("appKinds")
    public Map<String, String> getAppKinds() {
        return appKinds;
    }

    @ModelAttribute("dealKinds")
    public Map<String, String> getDealKinds() {
        return dealKinds;
    }

    @ModelAttribute("getWays")
    public Map<String, String> getGetWays() {
        return getWays;
    }

}
