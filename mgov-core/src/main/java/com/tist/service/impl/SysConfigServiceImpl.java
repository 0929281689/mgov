package com.tist.service.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.support.DefaultListableBeanFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;

import com.tist.domain.SysConfig;
import com.tist.repository.SysConfigRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.SysConfigService;

/**
 * 參數管理實作
 * 
 * @author Andy
 */
@Transactional
@Component("sysConfigService")
public class SysConfigServiceImpl extends CrudServiceImpl<SysConfig, String>
    implements SysConfigService {

    private SysConfigRepository repository;

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "parent",
        "createUserId",
        "createTime" };

    /**
     * 可以透過這個刪除singoleton bean來達到重新註冊的效果
     */
    @Resource
    private DefaultListableBeanFactory beanFactory;

    @Resource
    public void setRepository(SysConfigRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public SysConfig fetchAndUpdateBy(SysConfig source) {
        if (null == source) {
            return null;
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        SysConfig target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public List<SysConfig> findByParentIsNullOrderBySortAsc() {
        List<SysConfig> list = repository.findByParentIsNullOrderBySortAsc();
        return list;
    }

    @Override
    public List<SysConfig> findByParentNoOrderBySortAsc(String no) {
        return repository.findByParentNoOrderBySortAsc(no);
    }

    @Cacheable(cacheNames = "subConfigs", key = "#no", sync = true)
    @Override
    public Map<String, String> findMapByParentNo(String no) {
        List<SysConfig> configs = findByParentNoOrderBySortAsc(no);
        Map<String, String> map = new LinkedHashMap<>();
        for (SysConfig config : configs) {
            map.put(config.getId(), config.getName());
        }

        return map;

    }

    @Override
    public SysConfig findOneByParentAndNo(SysConfig parent, String no) {
        return repository.findOneByParentAndNo(parent, no);
    }

    @Override
    public SysConfig findOneByParentNoAndNo(String parentNo, String no) {
        return repository.findOneByParentNoAndNo(parentNo, no);
    }

    @Override
    public List<SysConfig> findAllByParentNoLike(String no) {
        return repository.findAllByParentNoLike(no);
    }

    @Override
    public List<SysConfig> findAllByParentsNo(String grandparentNo, String parentNo) {
        return repository.findAllByParentsNo(grandparentNo, parentNo);
    }

    @Override
    public SysConfig findByParentNoAndKeyword(String parentNo, String keyword) {
        return repository.findByParentNoAndKeyword(parentNo, keyword);
    }

    @Override
    public List<SysConfig> findAllByParentNoAndKeywords(
        String parentNo,
        List<String> keywords) {
        return repository.findAllByParentNoAndKeywords(parentNo, keywords);
    }

    @Override
    public List<SysConfig> findAllByParentNoAndKeywords(
        String parentNo,
        String keywords) {
        if (StringUtils.isEmpty(keywords)) {
            return new ArrayList<>();
        }
        List<String> words = Arrays.asList(StringUtils.split(keywords, ","));
        return findAllByParentNoAndKeywords(parentNo, words);
    }

    @Override
    public List<SysConfig> findAllByParentNoStartWithAndKeywords(
        String parentNo,
        List<String> keywords) {
        return repository.findAllByParentNoStartWithAndKeywords(parentNo, keywords);
    }

    @Override
    public List<SysConfig> findAllByParentNoStartWithAndKeywords(
        String parentNo,
        String keywords) {
        if (StringUtils.isEmpty(keywords)) {
            return new ArrayList<>();
        }
        List<String> words = Arrays.asList(StringUtils.split(keywords, ","));
        return findAllByParentNoStartWithAndKeywords(parentNo, words);
    }

}
