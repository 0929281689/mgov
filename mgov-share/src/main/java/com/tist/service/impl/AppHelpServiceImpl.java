package com.tist.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.persistence.Tuple;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.jxls.common.Context;
import org.jxls.util.JxlsHelper;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.tist.bean.AppCaseCounter;
import com.tist.bean.AppStatistics;
import com.tist.bean.LazyAppCase;
import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.domain.AppType;
import com.tist.domain.KpiWeight;
import com.tist.domain.User;
import com.tist.repository.AppHelpRepository;
import com.tist.repository.spec.AppHelpSpecification;
import com.tist.repository.spec.AppHelpSpecification.Condition;
import com.tist.service.AppHelpService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.KpiWeightService;
import com.tist.service.PublicServantService;
import com.tist.util.DateUtils;
import com.tist.util.PermitHelper;

@Transactional
@Service("com.tist.service.impl.AppHelpServiceImpl")
public class AppHelpServiceImpl extends CrudServiceImpl<AppHelp, String> implements AppHelpService {

    private AppHelpRepository repository;

    @Resource
    private PublicServantService publicServantService;

    @Resource
    private KpiWeightService kpiWeightService;

    @Resource
    public void setRepository(AppHelpRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public AppHelp fetchAndUpdateBy(AppHelp source) {
        return source;
    }

    @Override
    public String getNextAppNoByType(AppType type) {
        String year = DateUtils.format(LocalDate.now(), DateUtils.EEE);
        String prefix = String.format("%s%s", year, type.getCode());
        String lastNo = repository.findMaxAppNoByPrefix(prefix);
        int no = 0;
        if (!StringUtils.isEmpty(lastNo)) {
            String seqNo = StringUtils.substring(lastNo, prefix.length());
            no = Integer.parseInt(seqNo, 10);
        }
        no++;
        return String.format("%s%05d", prefix, no);
    }

    @Cacheable(cacheNames = "appStatistics", key = "#user.id", sync = true)
    @Override
    public AppStatistics getAppStatisticsByUser(User user) {
        AppStatistics appStatistics = new AppStatistics();
        AppHelpSpecification.Condition condition = createConditionByUser(user);

        List<Tuple> items = repository.findAllTuple(AppHelpSpecification.statistics(condition));
        for (Tuple item : items) {
            AppHelpStatus status = item.get(0, AppHelpStatus.class);
            Long count = item.get(1, Long.class);
            Double score = item.get(2, Double.class);
            long satisfaction = (score != null) ? (long) (score * 20l) : 0l;
            switch (status) {
            case 申請:
                appStatistics.increaseWaiting(count);
                appStatistics.increaseSatisfaction(satisfaction);
                break;
            case 公所初審中:
                appStatistics.increaseProcessing(count);
                appStatistics.increaseSatisfaction(satisfaction);
                break;
            case 公所退件:
                appStatistics.increaseRejected(count);
                appStatistics.increaseSatisfaction(satisfaction);
                break;
            case 公所初審結案:
            case 縣府複審結案:
            case 縣府複審中:
            case 縣府退件:
                appStatistics.increaseCompleted(count);
                appStatistics.increaseSatisfaction(satisfaction);
                break;
            case 拋轉:
                appStatistics.increaseProcessing(count);
                appStatistics.increaseSatisfaction(satisfaction);
                break;
            }
        }

        condition.setAppStart(null);
        condition.setAppStop(null);
        Tuple item = repository
            .findOneTuple(AppHelpSpecification.allTimeAvgSatisfaction(condition));
        Double avgScore = item.get(0, Double.class);
        long avgSatisfaction = (avgScore != null) ? (long) (avgScore * 20l) : 0l;
        appStatistics.setAlltimeAvgSatisfaction(avgSatisfaction);
        return appStatistics;
    }

    @Override
    public Page<AppHelp> findAll(String type, User user, Pageable pageable) {
        AppHelpSpecification.Condition condition = createConditionByUser(user);
        if (StringUtils.equals("processing", type)) {
            condition.getStatuses().add(AppHelpStatus.公所初審中);
            condition.getStatuses().add(AppHelpStatus.拋轉);
        } else if (StringUtils.equals("waiting", type)) {
            condition.getStatuses().add(AppHelpStatus.申請);
        } else if (StringUtils.equals("completed", type)) {
            condition.getStatuses().add(AppHelpStatus.公所初審結案);
            condition.getStatuses().add(AppHelpStatus.縣府複審結案);
            condition.getStatuses().add(AppHelpStatus.縣府複審中);
            condition.getStatuses().add(AppHelpStatus.縣府退件);
        } else if (StringUtils.equals("rejected", type)) {
            condition.getStatuses().add(AppHelpStatus.公所退件);
        } else if (StringUtils.equals("all", type)) {
            // 所有狀態
        }
        return repository.findAll(AppHelpSpecification.base(condition), pageable);
    }

    private AppHelpSpecification.Condition createConditionByUser(User user) {
        PermitHelper helper = publicServantService.findPermitHelperByUser(user);

        AppHelpSpecification.Condition condition = new AppHelpSpecification.Condition();
        condition.setAppStart(LocalDate.now().withDayOfMonth(1));
        condition.setAppStop(LocalDate.now());
        if (helper.isFirstOfficer() || helper.isMiddleOfficer()) {
            condition.setOfficer(user);
            condition.setTowns(helper.getAvaibleTowns());
        }
        return condition;
    }

    @Override
    public List<LazyAppCase> findAllLazyAppCase(AppHelpSpecification.Condition condition) {
        Map<String, KpiWeight> weights = kpiWeightService.findAllMap();

        List<LazyAppCase> list = new ArrayList<>();
        List<Tuple> items = repository.findAllTuple(AppHelpSpecification.lazy(condition));
        for (Tuple item : items) {
            LazyAppCase appCase = new LazyAppCase();
            appCase.setAppDate(item.get(0, LocalDate.class));
            appCase.setAppName(item.get(1, String.class));
            appCase.setAppId(item.get(2, String.class));
            appCase.setAppType(item.get(3, AppType.class));
            appCase.setStatus(item.get(4, AppHelpStatus.class));
            appCase.setCaseTownName(item.get(5, String.class));
            appCase.setCloseDate(item.get(6, LocalDate.class));
            Double score = item.get(7, Double.class);
            if (score != null) {
                appCase.setSatisfaction(score.floatValue());
            }
            String year = String.format("%03d", appCase.getAppDate().getYear() - 1911);
            if (weights.containsKey(year)) {
                KpiWeight weight = weights.get(year);
                if (weight.getAppTypeWeights().containsKey(appCase.getAppType())) {
                    appCase.setKpiTypeWeight(
                        weight.getAppTypeWeights().get(appCase.getAppType()).floatValue());
                }
                if (weight.getTownNameWeights().containsKey(appCase.getCaseTownName())) {
                    appCase.setKpiTownWeight(
                        weight.getTownNameWeights().get(appCase.getCaseTownName()).floatValue());
                }

            }

            list.add(appCase);
        }
        return list;
    }

    @Override
    public byte[] createReport(Condition condition, InputStream template) throws Exception {
        List<LazyAppCase> appCases = findAllLazyAppCase(condition);
        Map<String, AppCaseCounter> caseCounters = new HashMap<String, AppCaseCounter>();
        // 統計
        AppCaseCounter caseCounter;
        AppCaseCounter totalCaseCounter = new AppCaseCounter();
        for (LazyAppCase appCase : appCases) {
            if (!caseCounters.containsKey(appCase.getCaseTownName())) {
                caseCounter = new AppCaseCounter();
                caseCounter.setTitle(appCase.getCaseTownName());
                caseCounters.put(appCase.getCaseTownName(), caseCounter);
            }
            caseCounter = caseCounters.get(appCase.getCaseTownName());
            caseCounter.addAppCase(appCase);
            totalCaseCounter.addAppCase(appCase);
        }

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            Context context = new Context();
            context.putVar("caseCounters", caseCounters.values());
            context.putVar("appHelps", appCases);
            JxlsHelper.getInstance().processTemplate(template, baos, context);
            return baos.toByteArray();
        }
    }

    @Override
    public List<AppHelp> findByPersonId(String personId) {
        return repository.findByAppPersonPersonId(personId);
    }

    @Override
    public List<AppHelp> findByAppTypeAndPersonId(AppType appType, String id) {
        return repository.findByAppTypeAndAppPersonPersonId(appType, id);
    }
}
