package com.tist.service.impl;

import java.util.Objects;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.tist.domain.FileAttach;
import com.tist.domain.HomeLink;
import com.tist.domain.HomeLinkType;
import com.tist.repository.HomeLinkRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.FileAttachService;
import com.tist.service.HomeLinkService;
import com.tist.util.BeanTool;

/**
 * 相關連結實作
 * @author Andy
 */
@Transactional
@Service("homeLinkService")
public class HomeLinkServiceImpl extends CrudServiceImpl<HomeLink, String>
    implements HomeLinkService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "attach",
        "createUserId",
        "createTime" };

    private HomeLinkRepository repository;
    @Resource(name = "fileAttachService")
    private FileAttachService fileAttachService;

    @Resource
    public void setRepository(HomeLinkRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public HomeLink fetchAndUpdateBy(HomeLink source) {
        if (null == source) {
            return null;
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        HomeLink target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public HomeLink save(HomeLink source) {
        HomeLink target = fetchAndUpdateBy(source);
        if (!BeanTool.isEmpty(source, "attach.file")) {
            FileAttach attach = fileAttachService.save(source.getAttach().getFile());
            target.setAttach(attach);
        }

        if (Objects.isNull(target.getDisabled())) {
            target.setDisabled(false);
        }

        return repository.save(target);
    }

    @Override
    public HomeLink update(HomeLink source) {
        HomeLink target = fetchAndUpdateBy(source);
        if (source.getAttach() != null) {
            target.setAttach(fileAttachService.update(source.getAttach()));
        }

        if (Objects.isNull(target.getDisabled())) {
            target.setDisabled(false);
        }

        target = repository.save(target);
        return target;
    }

    @Override
    public Page<HomeLink> findByTypeAndDisabled(
        HomeLinkType type,
        boolean disabled,
        Pageable pageable) {

        return repository.findByTypeAndDisabled(type, disabled, pageable);
    }

}
