package com.tist.service.impl;

import java.time.LocalDateTime;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tist.domain.AppStatus;
import com.tist.domain.DownloadFile;
import com.tist.domain.FileAttach;
import com.tist.repository.DownloadFileRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.DownloadFileService;
import com.tist.service.FileAttachService;
import com.tist.util.BeanTool;

@Transactional
@Service("downloadFileService")
public class DownloadFileServiceImpl extends CrudServiceImpl<DownloadFile, String>
    implements DownloadFileService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "attach",
        "status" };

    @Resource(name = "fileAttachService")
    private FileAttachService fileAttachService;

    private DownloadFileRepository repository;

    @Override
    public DownloadFile fetchAndUpdateBy(DownloadFile source) {
        if (null == source) {
            return null;
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        DownloadFile target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public Page<DownloadFile> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public Page<DownloadFile> findByDisabledAndCreateTimeBetweenAndTitleLike(
        boolean disabled,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String keyword,
        Pageable pageable) {
        return repository.findByDisabledAndCreateTimeBetweenAndTitleLike(disabled, startDate,
            endDate, keyword, pageable);
    }

    @Override
    public Page<DownloadFile> findByTitleLike(String keyword, Pageable pageable) {
        return repository.findByTitleLike(keyword, pageable);
    }

    @Override
    public DownloadFile save(DownloadFile source) {
        DownloadFile target = fetchAndUpdateBy(source);
        if (!BeanTool.isEmpty(source, "attach.file")) {
            FileAttach attach = fileAttachService.save(source.getAttach().getFile());
            target.setAttach(attach);
        }
        target.setStatus(AppStatus.己通過);
        return repository.save(target);
    }

    @Resource
    public void setRepository(DownloadFileRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public DownloadFile update(DownloadFile source) {
        DownloadFile target = fetchAndUpdateBy(source);
        if (source.getAttach() != null) {
            target.setAttach(fileAttachService.update(source.getAttach()));
        }
        return repository.save(target);
    }

    @Override
    public Page<DownloadFile> findByDisabledAndTitleLike(
        boolean disabled,
        String keyword,
        Pageable pageable) {

        return repository.findByDisabledAndTitleLike(disabled, keyword, pageable);
    }
}
