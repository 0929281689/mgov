package com.tist.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.Bulletin;

public interface BulletinService extends CrudService<Bulletin, String> {
    List<Bulletin> findAll(Map<String, Object> conditions);

    Page<Bulletin> findAll(Map<String, Object> conditions, Pageable pageable);

    Page<Bulletin> findAll(Pageable pageable);

    List<Bulletin> findAll(String propertyName, Object value);

    Page<Bulletin> findByDepartIdAndDisabled(String departId, boolean disabled, Pageable pageable);

    Page<Bulletin> findByDisabled(boolean disabled, Pageable pageable);

    Page<Bulletin> findByDisabledAndCreateTimeBetweenAndTitleLike(
        boolean disabled,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String keyword,
        Pageable pageable);

    Page<Bulletin> findByDisabledAndTitleLike(boolean disabled, String keyword, Pageable pageable);
}
