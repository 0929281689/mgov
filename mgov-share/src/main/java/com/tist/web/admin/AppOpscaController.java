package com.tist.web.admin;

import java.util.Map;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.SysConfigResource;
import com.tist.config.MgovConfig;
import com.tist.constant.MainConfig;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppOpsca;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.CripLevelType;
import com.tist.domain.Gender;
import com.tist.service.AppHelpService;
import com.tist.service.AppOpscaService;
import com.tist.service.CountryCodeService;

/**
 * 中低老人特別照顧津貼申請作業
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.AppOpscaController")
@RequestMapping("/admin/app-opsca")
public class AppOpscaController extends ProcessController<AppOpscaService, AppOpsca> {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(AppOpscaController.class);

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private AppOpscaService appOpscaService;

    @Resource
    private MgovConfig mgovConfig;

    @SysConfigResource(MainConfig.SWIS_Z1_POSITION)
    private Map<String, String> positions;

    @SysConfigResource(MainConfig.SOCS_C2_CAREPOS)
    private Map<String, String> careRels;

    @SysConfigResource(MainConfig.SOCS_C2_APPIDL)
    private Map<String, String> appIdls;

    @SysConfigResource(MainConfig.SWIS_Z1_HOUSETYPE)
    private Map<String, String> houseTypes;

    @SysConfigResource(MainConfig.GRDS3_B1_CRIPTYPE)
    private Map<String, String> cripTypes;

    @EncodableResource(CripLevelType.class)
    private Map<String, CripLevelType> cripLevels;

    /**
     * 重要！繼承ProcessController者都需要此設定
     */
    @PostConstruct
    public void init() {
        setService(appOpscaService);
    }

    @Override
    protected AppOpsca prepareDefault() {
        CountryCode city = countryCodeService.findOne("code", mgovConfig.getCityCode());
        AppOpsca main = new AppOpsca();
        main.setAppNo(appHelpService.getNextAppNoByType(AppType.中低收入老人特照津貼));
        main.setStatus(AppHelpStatus.申請);
        AppHelpPerson person = new AppHelpPerson();
        main.setAppPerson(person);
        person.setGender(Gender.男);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);
        return main;
    }

    @ModelAttribute("positions")
    public Map<String, String> getPositions() {
        return positions;
    }

    @ModelAttribute("cripTypes")
    public Map<String, String> getCripTypes() {
        return cripTypes;
    }

    @ModelAttribute("cripLevels")
    public Map<String, CripLevelType> getCripLevels() {
        return cripLevels;
    }

    @ModelAttribute("careRels")
    public Map<String, String> getCareRels() {
        return careRels;
    }

    @ModelAttribute("appIdls")
    public Map<String, String> getAppIdls() {
        return appIdls;
    }

    @ModelAttribute("houseTypes")
    public Map<String, String> getHouseTypes() {
        return houseTypes;
    }

}
