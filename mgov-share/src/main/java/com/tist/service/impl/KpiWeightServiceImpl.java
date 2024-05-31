package com.tist.service.impl;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.config.MgovConfig;
import com.tist.domain.AppType;
import com.tist.domain.CountryCode;
import com.tist.domain.KpiWeight;
import com.tist.repository.KpiWeightRepository;
import com.tist.service.CountryCodeService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.KpiWeightService;

@Transactional
@Service("com.tist.service.impl.KpiWeightServiceImpl")
public class KpiWeightServiceImpl extends CrudServiceImpl<KpiWeight, String>
    implements KpiWeightService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "townWeights",
        "simpleTownWeights" };

    @Resource
    private KpiWeightRepository repository;

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private MgovConfig mgovConfig;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public KpiWeight fetchAndUpdateBy(KpiWeight source) {
        if (null == source) {
            return source;
        }

        source.getTownWeights().clear();
        for (Entry<String, Double> entry : source.getSimpleTownWeights().entrySet()) {
            CountryCode town = countryCodeService.findOne(entry.getKey());
            if (town != null) {
                source.getTownWeights().put(town, entry.getValue());
            }
        }
        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }
        KpiWeight target = findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        for (Entry<CountryCode, Double> entry : source.getTownWeights().entrySet()) {
            target.getTownWeights().replace(entry.getKey(), entry.getValue());
        }
        System.err.println(target.getTownWeights().size());
        return target;
    }

    @Override
    public KpiWeight createDefault(String year) {
        KpiWeight main = new KpiWeight();
        main.setYear(year);
        for (AppType type : AppType.values()) {
            if (type == AppType.預約案件) {
                continue;
            }
            main.getAppTypeWeights().put(type, 1d);
        }
        List<CountryCode> towns = countryCodeService
            .findAll("parent.code", mgovConfig.getCityCode());
        for (CountryCode town : towns) {
            main.getTownWeights().put(town, 1d);
        }
        return main;
    }

    @Override
    public Map<String, KpiWeight> findAllMap() {
        List<KpiWeight> items = repository.findAll();
        return items.stream().collect(Collectors.toMap(KpiWeight::getYear, i -> i));
    }

}
