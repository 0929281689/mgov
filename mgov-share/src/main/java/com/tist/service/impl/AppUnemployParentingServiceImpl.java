package com.tist.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.AppUnemployParenting;
import com.tist.domain.FileAttach;
import com.tist.repository.AppUnemployParentingRepository;
import com.tist.service.AppHelpPersonService;
import com.tist.service.AppHelpService;
import com.tist.service.AppUnemployParentingService;
import com.tist.service.CountryCodeService;
import com.tist.service.FileAttachService;
import com.tist.service.QuestionnaireFeedbackService;
import com.tist.service.SysConfigService;
import com.tist.util.BeanTool;

@Transactional
@Service("com.tist.service.impl.AppUnemployParentingServiceImpl")
public class AppUnemployParentingServiceImpl extends LazyProcessServiceImpl<AppUnemployParenting>
    implements AppUnemployParentingService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "appType",
        "appNo",
        "status",
        "firstOfficer",
        "middleOfficer",
        "topOfficer",
        "caseIsRun",
        "districtCloseDate",
        "signedMessage",
        "cert",
        "centralGovCaseNo",
        "attachs",
        "feedback",
        "createUserId",
        "createTime" };

    @Resource
    private AppHelpPersonService appHelpPersonService;

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private SysConfigService sysConfigService;

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private QuestionnaireFeedbackService questionnaireFeedbackService;

    @Resource
    private FileAttachService fileAttachService;

    @Resource
    private AppUnemployParentingRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public AppUnemployParenting fetchAndUpdateBy(AppUnemployParenting source) {
        if (null == source) {
            return null;
        }

        source.setAppPerson(appHelpPersonService.update(source.getAppPerson()));

        // 父、母親非必填(父親)
        if (Objects.isNull(source.getFather())
            || StringUtils.isEmpty(source.getFather().getPersonId()))
            source.setFather(null);
        else
            source.setFather(appHelpPersonService.update(source.getFather()));

        // 父、母親非必填(母親)
        if (Objects.isNull(source.getMother())
            || StringUtils.isEmpty(source.getMother().getPersonId()))
            source.setMother(null);
        else
            source.setMother(appHelpPersonService.update(source.getMother()));

        source.setFeedback(questionnaireFeedbackService.fetchAndUpdateBy(source.getFeedback()));

        BeanTool.mergeEntityTypeFields(source, sysConfigService, "payType", "liveStatus",
            "cripType", "helpType", "helpStatus", "helpNature");

        BeanTool.mergeEntityTypeFields(source, countryCodeService, "caseCity", "caseTown",
            "drawCity", "drawTown", "drawVill", "liveCity", "liveTown");

        // 小孩
        if (!Objects.isNull(source.getChildren()) && source.getChildren().size() > 0) {
            for (int i = 0; i <= source.getChildren().size() - 1; i++) {
                source.getChildren().set(i,
                    appHelpPersonService.update(source.getChildren().get(i)));
            }
        }

        source.setCaseCity(source.getAppPerson().getZapCity());
        source.setCaseTown(source.getAppPerson().getZapTown());

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            List<FileAttach> attachs = new ArrayList<>();
            fileAttachService.update(source.getAttachs(), attachs);
            source.setAttachs(attachs);
            return source;
        }

        AppUnemployParenting target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);

        fileAttachService.update(source.getAttachs(), target.getAttachs());
        return target;
    }

}
