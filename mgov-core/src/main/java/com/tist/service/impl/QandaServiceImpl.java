package com.tist.service.impl;

import java.time.LocalDateTime;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tist.domain.Qanda;
import com.tist.repository.QandaRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.QandaService;

/**
 * 常見問題實作
 * @author Andy
 */
@Transactional
@Service("qandaService")
public class QandaServiceImpl extends CrudServiceImpl<Qanda, String> implements QandaService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime" };

    private QandaRepository repository;

    @Override
    public Qanda fetchAndUpdateBy(Qanda source) {
        if (null == source) {
            return null;
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        Qanda target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public Page<Qanda> findAll(Map<String, Object> conditions, Pageable pageable) {
        return repository.findAll(conditions, pageable);
    }

    @Override
    public Page<Qanda> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public Page<Qanda> findByDisabledAndCreateTimeBetweenAndTitleLike(
        boolean disabled,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String keyword,
        Pageable pageable) {

        return repository.findByDisabledAndCreateTimeBetweenAndTitleLike(disabled, startDate,
            endDate, keyword, pageable);
    }

    @Override
    public Page<Qanda> findByDisabledAndTitleLike(
        boolean disabled,
        String keyword,
        Pageable pageable) {

        return repository.findByDisabledAndTitleLike(disabled, keyword, pageable);
    }

    @Resource
    public void setRepository(QandaRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }
}
