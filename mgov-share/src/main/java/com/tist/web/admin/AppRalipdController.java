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
import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppRalipd;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.CripLevelType;
import com.tist.domain.Gender;
import com.tist.service.AppHelpService;
import com.tist.service.AppRalipdService;
import com.tist.service.CountryCodeService;

/**
 * 低收入戶身障者租屋補助申請作業
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.AppRalipdController")
@RequestMapping("/admin/app-ralipd")
public class AppRalipdController extends ProcessController<AppRalipdService, AppRalipd> {

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private AppRalipdService appRalipdService;

    @Resource
    private MgovConfig mgovConfig;

    @SysConfigResource(MainConfig.SOCS_A2_APPTYPE)
    private Map<String, String> items;

    @SysConfigResource(MainConfig.GRDS3_B1_CRIPTYPE)
    private Map<String, String> cripTypes;

    @EncodableResource(CripLevelType.class)
    private Map<String, CripLevelType> cripLevels;

    @SysConfigResource(MainConfig.SWIS_Z1_RELATION)
    private Map<String, String> deputyRels;

    /**
     * 重要！繼承ProcessController者都需要此設定
     */
    @PostConstruct
    public void init() {
        setService(appRalipdService);
    }

    @Override
    protected AppRalipd prepareDefault() {
        CountryCode city = countryCodeService.findOne("code", mgovConfig.getCityCode());
        AppRalipd main = new AppRalipd();
        main.setAppNo(appHelpService.getNextAppNoByType(AppType.低收入戶身障者租屋補助));
        main.setStatus(AppHelpStatus.申請);
        AppHelpPerson person = new AppHelpPerson();
        main.setAppPerson(person);
        person.setGender(Gender.男);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);
        main.setLeaseCity(city);

        return main;
    }

    @ModelAttribute("items")
    public Map<String, String> getItems() {
        return items;
    }

    @ModelAttribute("cripTypes")
    public Map<String, String> getCripTypes() {
        return cripTypes;
    }

    @ModelAttribute("cripLevels")
    public Map<String, CripLevelType> getCripLevels() {
        return cripLevels;
    }

    @ModelAttribute("deputyRels")
    public Map<String, String> getDeputyRels() {
        return deputyRels;
    }

}
