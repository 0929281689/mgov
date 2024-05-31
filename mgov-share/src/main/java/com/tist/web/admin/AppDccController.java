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
import com.tist.domain.AppDcc;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.CripLevelType;
import com.tist.domain.Gender;
import com.tist.domain.LiveType;
import com.tist.service.AppDccService;
import com.tist.service.AppHelpService;
import com.tist.service.CountryCodeService;
import com.tist.service.DaycareAgencyService;

/**
 * 身心障礙日間照顧及住宿式照顧費用補助
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.AppDccController")
@RequestMapping("/admin/app-dcc")
public class AppDccController extends ProcessController<AppDccService, AppDcc> {

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private DaycareAgencyService daycareAgencyService;

    @Resource
    private AppDccService appDccService;

    @Resource
    private MgovConfig mgovConfig;

    @SysConfigResource(MainConfig.GRDS3_B1_CRIPTYPE)
    private Map<String, String> cripTypes;

    @EncodableResource(CripLevelType.class)
    private Map<String, CripLevelType> cripLevels;

    @EncodableResource(LiveType.class)
    private Map<String, LiveType> liveTypes;

    @SysConfigResource(MainConfig.SWIS_Z1_HELPTYPE)
    private Map<String, String> helpTypes;

    @SysConfigResource(MainConfig.SOCS_H3_HELPSTS)
    private Map<String, String> helpStatuses;

    @SysConfigResource(MainConfig.SOCS_H3_HELPNATURE)
    private Map<String, String> helpNatures;

    /** 托育養護機構 */
    private Map<String, String> daycareAgencys;

    /**
     * 重要！繼承ProcessController者都需要此設定
     */
    @PostConstruct
    public void init() {
        setService(appDccService);
    }

    @Override
    protected AppDcc prepareDefault() {
        CountryCode city = countryCodeService.findOne("code", mgovConfig.getCityCode());
        AppDcc main = new AppDcc();
        main.setAppNo(appHelpService.getNextAppNoByType(AppType.身心障礙日間照顧及住宿式照顧費用補助));
        main.setStatus(AppHelpStatus.申請);
        AppHelpPerson person = new AppHelpPerson();
        main.setAppPerson(person);
        person.setGender(Gender.男);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);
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

    @ModelAttribute("liveTypes")
    public Map<String, LiveType> getLiveTypes() {
        return liveTypes;
    }

    @ModelAttribute("helpTypes")
    public Map<String, String> getHelpTypes() {
        return helpTypes;
    }

    @ModelAttribute("helpStatuses")
    public Map<String, String> getHelpStatuses() {
        return helpStatuses;
    }

    @ModelAttribute("helpNatures")
    public Map<String, String> getHelpNatures() {
        return helpNatures;
    }

    @ModelAttribute("daycareAgencys")
    public Map<String, String> getDaycareAgencys() {
        if (null == daycareAgencys) {
            daycareAgencys = daycareAgencyService.findAllMap();
        }
        return daycareAgencys;
    }

}
