package com.tist.service.impl;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.jxls.reader.ReaderBuilder;
import org.jxls.reader.ReaderConfig;
import org.jxls.reader.XLSReader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.tist.bean.GovConfig;
import com.tist.domain.SysConfig;
import com.tist.service.SysConfigImportService;
import com.tist.service.SysConfigService;

@Service("sysConfigImportService")
public class SysConfigImportServiceImpl implements SysConfigImportService {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(SysConfigImportServiceImpl.class);

    @Resource
    private SysConfigService sysConfigService;

    @Override
    public void importFile(MultipartFile file) {
        File tmpFile;
        try {
            tmpFile = File.createTempFile("import", "xls");
            file.transferTo(tmpFile);
            try (
                InputStream configInput = getClass()
                    .getResourceAsStream("/jxls/sys-config.xml");
                InputStream xlsInput = new BufferedInputStream(
                    new FileInputStream(tmpFile))) {
                XLSReader mainReader = ReaderBuilder.buildFromXML(configInput);
                List<GovConfig> configs = new ArrayList<>();
                Map<String, Object> beans = new HashMap<>();
                beans.put("configs", configs);
                ReaderConfig.getInstance().setSkipErrors(true);
                mainReader.read(xlsInput, beans);
                configs.forEach(config -> {
                    LOGGER.debug(
                        "start import " + ToStringBuilder.reflectionToString(config));
                    String parentNo = config.getMainNo();
                    SysConfig parent = sysConfigService.findOne("no", parentNo);
                    if (null == parent) {
                        parent = new SysConfig();
                        parent.setNo(parentNo);
                        parent.setName(config.getMainDescription());
                        parent = sysConfigService.save(parent);
                    }
                    SysConfig child = sysConfigService
                        .findOneByParentAndNo(parent, config.getSubCode());
                    if (null == child) {
                        child = new SysConfig();
                        child.setParent(parent);
                        child.setNo(config.getSubCode());
                        child.setName(config.getSubDescription());
                        child = sysConfigService.save(child);
                    }

                });
                FileUtils.forceDelete(tmpFile);

                LOGGER.debug("import complete");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
