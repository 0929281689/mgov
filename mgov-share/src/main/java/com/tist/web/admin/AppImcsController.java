package com.tist.web.admin;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.apache.commons.codec.binary.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tist.annotation.SysConfigResource;
import com.tist.config.MgovConfig;
import com.tist.constant.MainConfig;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppImcs;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.Gender;
import com.tist.service.AppHelpService;
import com.tist.service.AppImcsService;
import com.tist.service.CountryCodeService;

import fr.opensagres.xdocreport.template.IContext;

/**
 * 傷病醫療看護費補助申請作業
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.AppImcsController")
@RequestMapping("/admin/app-imcs")
public class AppImcsController extends ProcessController<AppImcsService, AppImcs> {

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private AppImcsService appImcsService;

    @Resource
    private MgovConfig mgovConfig;

    @SysConfigResource(MainConfig.SWIS_Z1_POSITION)
    private Map<String, String> positions;

    @SysConfigResource(MainConfig.SOCS_A7_APPITEM)
    private Map<String, String> appItems;

    @SysConfigResource(MainConfig.SOCS_A7_APPIDL)
    private Map<String, String> appIdls;

    /**
     * 重要！繼承ProcessController者都需要此設定
     */
    @PostConstruct
    public void init() {
        setService(appImcsService);
    }

    @Override
    protected AppImcs prepareDefault() {
        CountryCode city = countryCodeService.findOne("code", mgovConfig.getCityCode());
        AppImcs main = new AppImcs();
        main.setAppNo(appHelpService.getNextAppNoByType(AppType.傷病醫療看護費補助));
        main.setStatus(AppHelpStatus.申請);
        AppHelpPerson person = new AppHelpPerson();
        main.setAppPerson(person);
        person.setGender(Gender.男);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);
        return main;
    }

    @Override
    protected void additionalContextSetting(AppImcs main, IContext context) {
        List<String> appItemBoxs = Arrays.asList(new String[] { "□", "□", "□" });
        if (!main.getAppItems().isEmpty()) {
            int idx = 0;
            String code = main.getAppItems().get(0).getNo();
            if (getAppItems().size() == 2) {
                idx = 2;
            } else if (StringUtils.equals("C", code)) {
                idx = 0;
            }
            appItemBoxs.set(idx, "■");
        }
        context.put("appItemBoxs", appItemBoxs);
    }

    @ModelAttribute("positions")
    public Map<String, String> getPositions() {
        return positions;
    }

    @ModelAttribute("appItems")
    public Map<String, String> getAppItems() {
        return appItems;
    }

    @ModelAttribute("appIdls")
    public Map<String, String> getAppIdls() {
        return appIdls;
    }

}
