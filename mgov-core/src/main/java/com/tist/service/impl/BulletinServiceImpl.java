package com.tist.service.impl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.tist.domain.Bulletin;
import com.tist.domain.FileAttach;
import com.tist.repository.BulletinRepository;
import com.tist.service.BulletinService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.DepartmentService;
import com.tist.service.FileAttachService;
import com.tist.util.BeanTool;

/**
 * 公告資訊實作
 * @author Andy
 *
 */
@Transactional
@Service("bulletinService")
public class BulletinServiceImpl extends CrudServiceImpl<Bulletin, String>
    implements BulletinService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "attachs",
        "createUserId",
        "createTime" };

    @Resource
    private DepartmentService departmentService;
    @Resource(name = "fileAttachService")
    private FileAttachService fileAttachService;

    BulletinRepository repository;

    @Override
    public Bulletin delete(String id) {
        Bulletin target = repository.findOne(id);
        // 先取得資料後刪除檔案
        if (target.getAttachs() != null) {
            for (int i = 0; i < target.getAttachs().size(); i++) {
                fileAttachService.delete(target.getAttachs().get(i));
            }
        }
        return delete(target);
    }

    @Override
    public Bulletin fetchAndUpdateBy(Bulletin source) {
        if (null == source) {
            return null;
        }
        if (!BeanTool.isEmpty(source, "depart.id")) {
            source.setDepart(departmentService.findOne(source.getDepart().getId()));
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        Bulletin target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public List<Bulletin> findAll(Map<String, Object> conditions) {
        return repository.findAll(conditions);
    }

    @Override
    public Page<Bulletin> findAll(Map<String, Object> conditions, Pageable pageable) {
        return repository.findAll(conditions, pageable);
    }

    @Override
    public Page<Bulletin> findAll(Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public List<Bulletin> findAll(String propertyName, Object value) {
        return repository.findAll(propertyName, value);
    }

    @Override
    public Page<Bulletin> findByDepartIdAndDisabled(
        String departId,
        boolean disabled,
        Pageable pageable) {
        return repository.findByDepartIdAndDisabled(departId, disabled, pageable);
    }

    @Override
    public Page<Bulletin> findByDisabled(boolean disabled, Pageable pageable) {
        return repository.findByDisabled(disabled, pageable);
    }

    @Override
    public Page<Bulletin> findByDisabledAndCreateTimeBetweenAndTitleLike(
        boolean disabled,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String keyword,
        Pageable pageable) {

        return repository.findByDisabledAndCreateTimeBetweenAndTitleLike(disabled, startDate,
            endDate, keyword, pageable);
    }

    @Override
    public Page<Bulletin> findByDisabledAndTitleLike(
        boolean disabled,
        String keyword,
        Pageable pageable) {

        return repository.findByDisabledAndTitleLike(false, keyword, pageable);
    }

    @Override
    public Bulletin save(Bulletin source) {
        Bulletin target = fetchAndUpdateBy(source);
        // 上傳多檔
        if (source.getAttachs() != null) {
            List<FileAttach> attachs = new ArrayList<FileAttach>();
            // 如果id不是空的(代表修改)，保留舊檔
            if (target.getAttachs() != null && target.getId() != null) {
                attachs = target.getAttachs();
            }
            for (int i = 0; i < source.getAttachs().size(); i++) {
                if (source.getAttachs().get(i).getFile().isEmpty()) {
                    continue;
                }
                FileAttach file = fileAttachService.save(source.getAttachs().get(i).getFile());
                attachs.add(file);
            }
            target.setAttachs(attachs);
        }

        if (Objects.isNull(target.getDisabled())) {
            target.setDisabled(false);
        }

        return repository.save(target);
    }

    @Resource
    public void setRepository(BulletinRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }
}
