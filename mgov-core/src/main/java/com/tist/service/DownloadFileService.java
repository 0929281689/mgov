package com.tist.service;

import java.time.LocalDateTime;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.tist.domain.DownloadFile;

public interface DownloadFileService extends CrudService<DownloadFile, String> {

    Page<DownloadFile> findAll(Pageable pageable);

    Page<DownloadFile> findByTitleLike(String keyword, Pageable pageable);

    Page<DownloadFile> findByDisabledAndTitleLike(
        boolean disabled,
        String keyword,
        Pageable pageable);

    Page<DownloadFile> findByDisabledAndCreateTimeBetweenAndTitleLike(
        boolean disabled,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String keyword,
        Pageable pageable);

}
