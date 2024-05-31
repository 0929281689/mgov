package com.tist.service.impl;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.AppDcc;
import com.tist.domain.FileAttach;
import com.tist.repository.AppDccRepository;
import com.tist.service.AppDccService;
import com.tist.service.AppHelpPersonService;
import com.tist.service.AppHelpService;
import com.tist.service.CountryCodeService;
import com.tist.service.DaycareAgencyService;
import com.tist.service.FileAttachService;
import com.tist.service.QuestionnaireFeedbackService;
import com.tist.service.SysConfigService;
import com.tist.util.BeanTool;

@Transactional
@Service("com.tist.service.impl.AppDccServiceImpl")
public class AppDccServiceImpl extends LazyProcessServiceImpl<AppDcc>
    implements AppDccService {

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
    private DaycareAgencyService daycareAgencyService;

    @Resource
    private AppDccRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public AppDcc fetchAndUpdateBy(AppDcc source) {
        if (null == source) {
            return null;
        }
        source.setAppPerson(appHelpPersonService.fetchAndUpdateBy(source.getAppPerson()));
        source.setFeedback(
            questionnaireFeedbackService.fetchAndUpdateBy(source.getFeedback()));

        BeanTool.mergeEntityTypeFields(source, daycareAgencyService, "daycareAgency");
        BeanTool.mergeEntityTypeFields(
            source,
            sysConfigService,
            "payType",
            "liveStatus",
            "cripType",
            "helpType",
            "helpStatus",
            "helpNature");

        BeanTool.mergeEntityTypeFields(
            source,
            countryCodeService,
            "caseCity",
            "caseTown",
            "drawCity",
            "drawTown",
            "drawVill",
            "liveCity",
            "liveTown");

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            List<FileAttach> attachs = new ArrayList<>();
            fileAttachService.update(source.getAttachs(), attachs);
            source.setAttachs(attachs);
            return source;
        }

        AppDcc target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        fileAttachService.update(source.getAttachs(), target.getAttachs());
        return target;
    }

}
