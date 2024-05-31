package com.tist.service.impl;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.core.convert.ConversionService;
import org.springframework.stereotype.Service;

import com.tist.constant.MainConfig;
import com.tist.domain.AppDm;
import com.tist.domain.AppDmNotice;
import com.tist.domain.FileAttach;
import com.tist.domain.SysConfig;
import com.tist.repository.AppDmRepository;
import com.tist.service.AppDmService;
import com.tist.service.AppHelpPersonService;
import com.tist.service.AppHelpService;
import com.tist.service.CountryCodeService;
import com.tist.service.FileAttachService;
import com.tist.service.QuestionnaireFeedbackService;
import com.tist.service.SysConfigService;
import com.tist.util.BeanTool;
import com.tist.ws.icf.AppQueryResult;
import com.tist.ws.icf.DcQueryFilter;
import com.tist.ws.icf.IcfService;

@Transactional
@Service("com.tist.service.impl.AppDmServiceImpl")
public class AppDmServiceImpl extends LazyProcessServiceImpl<AppDm>
    implements AppDmService {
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
        "notice",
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
    private AppDmRepository repository;

    @Resource
    private IcfService icfService;

    @Resource
    private ConversionService conversionService;

    @PostConstruct
    public void init() {
        setRepository(repository);
    }

    @Override
    public AppDm fetchAndUpdateBy(AppDm source) {
        if (null == source) {
            return null;
        }
        source.setMainWelfareServices(
            sysConfigService.findAll(source.getMainWelfareServiceIds()));
        source.setSubWelfareServices(
            sysConfigService.findAll(source.getSubWelfareServiceIds()));
        source.setAppPerson(appHelpPersonService.fetchAndUpdateBy(source.getAppPerson()));
        source.setFeedback(
            questionnaireFeedbackService.fetchAndUpdateBy(source.getFeedback()));

        BeanTool.mergeEntityTypeFields(
            source,
            sysConfigService,
            "payType",
            "liveSituation",
            "cripType",
            "jobKind",
            "familyEconstat",
            "contRel",
            "careRel",
            "asseSite",
            "commMode",
            "language",
            "cripReason",
            "noNeed");

        BeanTool.mergeEntityTypeFields(
            source,
            countryCodeService,
            "caseCity",
            "caseTown",
            "paperCity",
            "paperTown",
            "paperVill");

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            List<FileAttach> attachs = new ArrayList<>();
            fileAttachService.update(source.getAttachs(), attachs);
            source.setAttachs(attachs);
            return source;
        }

        AppDm target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        fileAttachService.update(source.getAttachs(), target.getAttachs());
        return target;
    }

    @Override
    public Map<String, Map<String, String>> findSubWelfares() {
        List<SysConfig> mains = sysConfigService
            .findByParentNoOrderBySortAsc(MainConfig.GRDS_B1_WELFARE_NEED);
        Map<String, Map<String, String>> subs = mains.stream().collect(
            Collectors
                .toMap(SysConfig::getId, main -> new LinkedHashMap<String, String>()));
        Map<String, String> no2MainIds = mains
            .stream()
            .collect(Collectors.toMap(SysConfig::getNo, SysConfig::getId));

        List<SysConfig> configs = sysConfigService
            .findAllByParentNoLike(MainConfig.GRDS_B1_WELFARE_ECON + "-%");
        for (SysConfig config : configs) {
            String parentNo = StringUtils.substringAfter(config.getParent().getNo(), "-");
            subs.get(no2MainIds.get(parentNo)).put(config.getId(), config.getName());
        }
        return subs;
    }

    @Override
    public List<AppDm> findAssignsByFirstOfficerId(String id) {
        return repository.findAssignsByFirstOfficerId(id);
    }

    @Override
    public AppDm createByNotice(AppDmNotice notice) {
        AppDm appDm = repository.findOne("notice", notice);
        if (null == appDm) {
            DcQueryFilter dcFilter = new DcQueryFilter();
            dcFilter.setQcityNo(notice.getCity().getCode());
            dcFilter.setQfrequency(notice.getFrequency());
            dcFilter.setQidNo(notice.getIdNo());
            AppQueryResult appResult = icfService.qws1070(dcFilter);
            if (0 == appResult.getCode()) {
                appDm = conversionService.convert(appResult.getAppDc(), AppDm.class);
                appDm = save(appDm);
            }
        }
        return appDm;
    }

}
