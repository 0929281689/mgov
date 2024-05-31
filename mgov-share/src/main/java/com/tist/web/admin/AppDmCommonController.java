package com.tist.web.admin;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.SysConfigResource;
import com.tist.config.MgovConfig;
import com.tist.constant.MainConfig;
import com.tist.domain.AppDm;
import com.tist.domain.AppHelpPerson;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.CripLevelType;
import com.tist.domain.DmAppKind;
import com.tist.domain.DmCareStatusType;
import com.tist.domain.Gender;
import com.tist.service.AppDmService;
import com.tist.service.AppHelpService;
import com.tist.service.CountryCodeService;
import com.tist.util.BeanTool;

import fr.opensagres.xdocreport.template.IContext;

public class AppDmCommonController extends ProcessController<AppDmService, AppDm> {

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private AppDmService appDmService;

    @Resource
    private MgovConfig mgovConfig;

    @SysConfigResource(MainConfig.GRDS3_B1_CRIPTYPE)
    private Map<String, String> cripTypes;

    @EncodableResource(CripLevelType.class)
    private Map<String, CripLevelType> cripLevels;

    @EncodableResource(DmAppKind.class)
    private Map<String, DmAppKind> appKinds;

    @SysConfigResource(MainConfig.GRDS_B1_JOB_KIND)
    private Map<String, String> jobKinds;

    @SysConfigResource(MainConfig.GRDS3_B1_FAMECONSTAT)
    private Map<String, String> familyEconstats;

    @SysConfigResource(MainConfig.GRDS3_B1_CONT_REL)
    private Map<String, String> contRels;

    @SysConfigResource(MainConfig.GRDS3_B1_CARE_REL)
    private Map<String, String> careRels;

    @SysConfigResource(MainConfig.GRDS3_B1_ASSE_SITE)
    private Map<String, String> asseSites;

    @SysConfigResource(MainConfig.GRDS3_B1_COMM_MODE)
    private Map<String, String> commModes;

    @SysConfigResource(MainConfig.GRDS3_B1_LANGUAGE)
    private Map<String, String> languages;

    @SysConfigResource(MainConfig.GRDS_B1_CRIPREASON)
    private Map<String, String> cripReasons;

    @SysConfigResource(MainConfig.GRDS_B1_NO_NEED)
    private Map<String, String> noNeeds;

    @SysConfigResource(MainConfig.GRDS_B1_WELFARE_NEED)
    private Map<String, String> mainWelfareServices;

    @SysConfigResource(MainConfig.GRDS_B1_LIVE_STATUS)
    private Map<String, String> liveSituations;

    private Map<String, Map<String, String>> subWelfareServices;

    /**
     * 重要！繼承ProcessController者都需要此設定
     */
    @PostConstruct
    public void init() {
        setService(appDmService);
    }

    @Override
    protected AppDm prepareDefault() {
        CountryCode city = countryCodeService.findOne("code", mgovConfig.getCityCode());
        AppDm main = new AppDm();
        main.setAppNo(appHelpService.getNextAppNoByType(AppType.身心障礙證明換證));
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
    protected void additionalContextSetting(AppDm main, IContext context) {
        String eduLevel = getReportCheckboxs(getEduLevels(),
            BeanTool.getPropertyString(main, "appPerson.eduLevel.id"));
        context.put("eduLevel", eduLevel);

        String jobKind = getReportCheckboxs(getJobKinds(),
            BeanTool.getPropertyString(main, "jobKind.id"));
        context.put("jobKind", jobKind);

        String liveSituation = getReportCheckboxs(getLiveSituations(),
            BeanTool.getPropertyString(main, "liveSituation.id"));
        context.put("liveSituation", liveSituation);

        String familyEconstat = getReportCheckboxs(getFamilyEconstats(),
            main.getFamilyEconstat().getId());
        context.put("familyEconstat", familyEconstat);

        // 照顧負荷狀況勾選設定
        List<String> careStatusBoxs = Arrays.asList("□", "□", "□", "□");
        List<Integer> careStatusNumbers = Arrays.asList(0, 0, 0);
        if (main.getCareStatusNumbers().containsKey(DmCareStatusType.家中尚有其他45歲以上身心障礙者)) {
            careStatusBoxs.set(0, "■");
            careStatusNumbers.set(0,
                main.getCareStatusNumbers().get(DmCareStatusType.家中尚有其他45歲以上身心障礙者));
        }
        if (main.getCareStatusNumbers().containsKey(DmCareStatusType.家中尚有其他45歲以下身心障礙者)) {
            careStatusBoxs.set(1, "■");
            careStatusNumbers.set(1,
                main.getCareStatusNumbers().get(DmCareStatusType.家中尚有其他45歲以下身心障礙者));
        }
        if (main.getCareStatusNumbers().containsKey(DmCareStatusType.家中尚有65歲以上老人_非身心障礙者)) {
            careStatusBoxs.set(2, "■");
            careStatusNumbers.set(2,
                main.getCareStatusNumbers().get(DmCareStatusType.家中尚有65歲以上老人_非身心障礙者));
        }
        if (main.getCareStatusNumbers().isEmpty()) {
            careStatusBoxs.set(3, "■");
        }
        context.put("careStatusBoxs", careStatusBoxs);
        context.put("careStatusNumbers", careStatusNumbers);

        String contRel = getReportRelationBoxs(getContRels(),
            BeanTool.getPropertyString(main, "contRel.id"), main.getContTitle(),
            main.getContRelOther());
        context.put("contRel", contRel);

        String careRel = getReportRelationBoxs(getCareRels(),
            BeanTool.getPropertyString(main, "careRel.id"), main.getCareTitle(),
            main.getCareRelOther());
        context.put("careRel", careRel);

        String langId = BeanTool.getPropertyString(main, "language.id");
        String commMode = getReportCommModeBoxs(getCommModes(), main.getCommMode().getId(),
            getLanguages(), langId);
        context.put("commMode", commMode);

        String cripReason = getReportCheckboxs(getCripReasons(),
            BeanTool.getPropertyString(main, "cripReason.id"));
        context.put("cripReason", cripReason);

        List<String> requireWelfareServiceBoxs = (Boolean.TRUE
            .equals(main.getRequireWelfareSerivce())) ? Arrays.asList("□", "■")
                : Arrays.asList("■", "□");
        context.put("requireWelfareServiceBoxs", requireWelfareServiceBoxs);

        String noNeed = getReportCheckboxs(getNoNeeds(),
            BeanTool.getPropertyString(main, "noNeed.id"));
        context.put("noNeed", noNeed);

        StringBuilder welfareService = new StringBuilder();
        int idx = 0;
        for (Entry<String, String> entry : getMainWelfareServices().entrySet()) {
            idx++;
            String box = (main.getMainWelfareServiceIds().contains(entry.getKey())) ? "■" : "□";
            welfareService.append(box + idx + "." + entry.getValue());
            if (getSubWelfareServices().containsKey(entry.getKey())) {
                Map<String, String> sws = getSubWelfareServices().get(entry.getKey());
                if (!sws.isEmpty()) {
                    welfareService.append("（請續就以下項目勾選）\r\n");
                    for (Entry<String, String> entry2 : sws.entrySet()) {
                        box = (main.getSubWelfareServiceIds().contains(entry2.getKey())) ? "■"
                            : "□";
                        welfareService.append(box + entry2.getValue());

                    }
                }
            }
            welfareService.append("\r\n");
        }
        context.put("welfareService", welfareService.toString());
    }

    private String getReportCheckboxs(Map<String, String> options, String defaultId) {
        return options.entrySet().stream().map(e -> {
            String box = (StringUtils.equals(e.getKey(), defaultId)) ? "■" : "□";
            return box + e.getValue();
        }).collect(Collectors.joining(" "));
    }

    private String getReportRelationBoxs(
        Map<String, String> options,
        String defaultId,
        String title,
        String other) {
        return options.entrySet().stream().map(e -> {
            String box = (StringUtils.equals(e.getKey(), defaultId)) ? "■" : "□";
            String result = box + e.getValue();
            if (StringUtils.contains(e.getValue(), "親戚")) {
                result += "（稱謂：" + title + "　）";
            }
            if (StringUtils.contains(e.getValue(), "其他")) {
                result += "（請說明：" + other + "　）";
            }
            return result;
        }).collect(Collectors.joining(" "));
    }

    private String getReportCommModeBoxs(
        Map<String, String> options,
        String defaultId,
        Map<String, String> langOptions,
        String langId) {
        return options.entrySet().stream().map(e -> {
            String box = (StringUtils.equals(e.getKey(), defaultId)) ? "■" : "□";
            String result = box + e.getValue();
            if (StringUtils.contains(e.getValue(), "口語")) {
                result += "(" + getReportCheckboxs(langOptions, langId) + ")";
            }
            return result;
        }).collect(Collectors.joining(" "));
    }

    @ModelAttribute("cripTypes")
    public Map<String, String> getCripTypes() {
        return cripTypes;
    }

    @ModelAttribute("cripLevels")
    public Map<String, CripLevelType> getCripLevels() {
        return cripLevels;
    }

    @ModelAttribute("appKinds")
    public Map<String, DmAppKind> getAppKinds() {
        return appKinds;
    }

    @ModelAttribute("jobKinds")
    public Map<String, String> getJobKinds() {
        return jobKinds;
    }

    @ModelAttribute("familyEconstats")
    public Map<String, String> getFamilyEconstats() {
        return familyEconstats;
    }

    @ModelAttribute("contRels")
    public Map<String, String> getContRels() {
        return contRels;
    }

    @ModelAttribute("careRels")
    public Map<String, String> getCareRels() {
        return careRels;
    }

    @ModelAttribute("asseSites")
    public Map<String, String> getAsseSites() {
        return asseSites;
    }

    @ModelAttribute("commModes")
    public Map<String, String> getCommModes() {
        return commModes;
    }

    @ModelAttribute("languages")
    public Map<String, String> getLanguages() {
        return languages;
    }

    @ModelAttribute("cripReasons")
    public Map<String, String> getCripReasons() {
        return cripReasons;
    }

    @ModelAttribute("noNeeds")
    public Map<String, String> getNoNeeds() {
        return noNeeds;
    }

    @ModelAttribute("mainWelfareServices")
    public Map<String, String> getMainWelfareServices() {
        return mainWelfareServices;
    }

    @ModelAttribute("subWelfareServices")
    public Map<String, Map<String, String>> getSubWelfareServices() {
        if (null == subWelfareServices) {
            subWelfareServices = appDmService.findSubWelfares();
        }
        return subWelfareServices;
    }

    @ModelAttribute("liveSituations")
    public Map<String, String> getLiveSituations() {
        return liveSituations;
    }
}