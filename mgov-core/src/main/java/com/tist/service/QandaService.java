package com.tist.service;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.Qanda;

public interface QandaService extends CrudService<Qanda, String> {

    Page<Qanda> findAll(Map<String, Object> conditions, Pageable pageable);

    Page<Qanda> findAll(Pageable pageable);

    Page<Qanda> findByDisabledAndCreateTimeBetweenAndTitleLike(
        boolean disabled,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String keyword,
        Pageable pageable);

    Page<Qanda> findByDisabledAndTitleLike(boolean disabled, String keyword, Pageable pageable);
}
