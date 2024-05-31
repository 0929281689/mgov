package com.tist.service.impl;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.AppOpsca;
import com.tist.domain.FileAttach;
import com.tist.repository.AppOpscaRepository;
import com.tist.service.AppHelpPersonService;
import com.tist.service.AppHelpService;
import com.tist.service.AppOpscaService;
import com.tist.service.CountryCodeService;
import com.tist.service.FileAttachService;
import com.tist.service.QuestionnaireFeedbackService;
import com.tist.service.SysConfigService;
import com.tist.util.BeanTool;

@Transactional
@Service("com.tist.service.impl.AppOpscaServiceImpl")
public class AppOpscaServiceImpl extends LazyProcessServiceImpl<AppOpsca>
    implements AppOpscaService {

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
    private AppOpscaRepository repository;

    @PostConstruct
    public void init() {
        setRepository(repository);
    }

    @Override
    public AppOpsca fetchAndUpdateBy(AppOpsca source) {
        if (null == source) {
            return null;
        }
        source.setAppPerson(appHelpPersonService.fetchAndUpdateBy(source.getAppPerson()));
        source
            .setCarePerson(appHelpPersonService.fetchAndUpdateBy(source.getCarePerson()));

        source.setFeedback(
            questionnaireFeedbackService.fetchAndUpdateBy(source.getFeedback()));

        BeanTool.mergeEntityTypeFields(
            source,
            sysConfigService,
            "payType",
            "liveStatus",
            "appIdl",
            "careRel",
            "careCripType");

        BeanTool
            .mergeEntityTypeFields(source, countryCodeService, "caseCity", "caseTown");

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            List<FileAttach> attachs = new ArrayList<>();
            fileAttachService.update(source.getAttachs(), attachs);
            source.setAttachs(attachs);
            return source;
        }

        AppOpsca target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        fileAttachService.update(source.getAttachs(), target.getAttachs());
        return target;
    }

}
