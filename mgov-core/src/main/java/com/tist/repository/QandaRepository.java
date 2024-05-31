package com.tist.repository;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.Qanda;

public interface QandaRepository extends BaseRepository<Qanda, String> {

    Page<Qanda> findByDisabledAndCreateTimeBetweenAndTitleLike(
        boolean disabled,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String keyword,
        Pageable pageable);

    Page<Qanda> findByDisabledAndTitleLike(boolean disabled, String keyword, Pageable pageable);

}
