package com.tist.service.impl;

import java.io.File;
import java.io.IOException;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.config.TistAdminConfig;
import com.tist.domain.MobileApp;
import com.tist.domain.MobileAppType;
import com.tist.repository.MobileAppRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.FileAttachService;
import com.tist.service.MobileAppService;

import net.dongliu.apk.parser.ApkParser;
import net.dongliu.apk.parser.bean.ApkMeta;

@Transactional
@Service("com.tist.service.impl.MobileAppServiceImpl")
public class MobileAppServiceImpl extends CrudServiceImpl<MobileApp, String>
    implements MobileAppService {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(MobileAppServiceImpl.class);

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "version",
        "appFile" };

    @Resource
    private MobileAppRepository repository;

    @Resource
    private TistAdminConfig config;

    @Resource
    private FileAttachService fileAttachService;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public MobileApp fetchAndUpdateBy(MobileApp source) {
        if (null == source) {
            return null;
        }
        source.setAppFile(fileAttachService.update(source.getAppFile()));
        loadAppMeta(source);
        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        MobileApp target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        target.setAppFile(fileAttachService.update(source.getAppFile()));
        loadAppMeta(target);
        return target;
    }

    private void loadAppMeta(MobileApp mobileApp) {
        if (mobileApp.getAppFile() != null) {
            File file = new File(config.getUpload(), mobileApp.getAppFile().getPath());
            try (ApkParser parser = new ApkParser(file)) {
                ApkMeta meta = parser.getApkMeta();
                mobileApp.setLabel(meta.getLabel());
                mobileApp.setPackageName(meta.getPackageName());
                mobileApp.setVersion(meta.getVersionName());
                mobileApp.setType(MobileAppType.android);
            } catch (IOException e) {
                LOGGER.error(e.getLocalizedMessage(), e);
            }
        }
    }

    @Override
    public String findLastVersionByPackageName(String name) {
        String version = "";
        MobileApp app = findLastByPackageName(name);
        if (app != null) {
            version = app.getVersion();
        }
        return version;
    }

    @Override
    public MobileApp findLastByPackageName(String name) {
        return repository.findFirstByPackageNameOrderByVersionDesc(name);
    }
}
