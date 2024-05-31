package com.tist.web.admin;

import java.util.Map;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tist.annotation.EncodableResource;
import com.tist.bean.QueryContext;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppSwis;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.Gender;
import com.tist.domain.SysConfig;
import com.tist.service.AppHelpService;
import com.tist.service.AppSwisService;
import com.tist.service.CountryCodeService;
import com.tist.service.SysConfigService;

public class AppSwisCommonController extends ProcessController<AppSwisService, AppSwis> {

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private AppSwisService appSwisService;

    @Value("${mgov.city-code}")
    private String cityCode;

    @Resource
    private CountryCodeService countryCodeService;

    @EncodableResource(Gender.class)
    private Map<String, Gender> genders;

    @Resource
    private SysConfigService sysConfigService;

    @RequestMapping("/{sysConfigNo}/add")
    public String add(@PathVariable String sysConfigNo, Model model) {

        addSysConfigTypeToModel(sysConfigNo, model);
        addHelpReasonToModel(sysConfigNo, model);

        return add(model);
    }

    /**
     * 扶助事項
     * 
     * @param sysConfigNo
     * @param model
     */
    private void addHelpReasonToModel(String sysConfigNo, Model model) {
        Map<String, String> helpReasonItems = sysConfigService
            .findMapByParentNo(sysConfigNo.toUpperCase());
        model.addAttribute("helpReasonItems", helpReasonItems);
    }

    /**
     * 扶助類型
     * 
     * @param sysConfigNo
     * @param model
     */
    private void addSysConfigTypeToModel(String sysConfigNo, Model model) {
        SysConfig sysConfig = sysConfigService.findOneByParentAndNo(null,
            sysConfigNo.toUpperCase());
        model.addAttribute("swisConfig", sysConfig);
    }

    /**
     * 各扶助類型的 Index 頁
     * 
     * @param queryContext
     * @param sysConfigNo
     * @param model
     * @return
     */
    @RequestMapping("/{sysConfigNo}")
    public String indexByAppType(
        @ModelAttribute("queryContext") QueryContext queryContext,
        @PathVariable String sysConfigNo,
        Model model) {

        SysConfig sysConfig = sysConfigService.findOneByParentAndNo(null,
            sysConfigNo.toUpperCase());
        queryContext.getConditions().put("swisType.id", sysConfig.getId());
        model.addAttribute("sysConfigNo", sysConfigNo);

        return index(queryContext, model);
    }

    /**
     * 重要！繼承ProcessController者都需要此設定
     */
    @PostConstruct
    public void init() {
        setService(appSwisService);
    }

    @Override
    protected AppSwis prepareDefault() {
        CountryCode city = countryCodeService.findOne("code", cityCode);
        AppSwis main = new AppSwis();
        main.setAppNo(appHelpService.getNextAppNoByType(AppType.特境家庭生活扶助));
        main.setStatus(AppHelpStatus.申請);
        AppHelpPerson person = new AppHelpPerson();
        main.setAppPerson(person);
        person.setGender(Gender.男);
        person.setZapCity(city);
        person.setConCity(city);
        main.setCaseCity(city);
        return main;
    }

    /**
     * 各扶助類型的 update 頁
     * 
     * @param sysConfigNo
     * @param id
     * @param model
     * @return
     */
    @RequestMapping("/{sysConfigNo}/update/{id}")
    public String update(
        @PathVariable("sysConfigNo") String sysConfigNo,
        @PathVariable("id") String id,
        Model model) {

        addSysConfigTypeToModel(sysConfigNo, model);
        addHelpReasonToModel(sysConfigNo, model);

        return edit(id, model);
    }
}