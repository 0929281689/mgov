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

import com.tist.domain.DaycareAgency;
import com.tist.service.DaycareAgencyImportService;
import com.tist.service.DaycareAgencyService;

@Service("com.tist.service.impl.DaycareAgencyImportServiceImpl")
public class DaycareAgencyImportServiceImpl implements DaycareAgencyImportService {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(DaycareAgencyImportServiceImpl.class);

    @Resource
    private DaycareAgencyService daycareAgencyService;

    @Override
    public void importFile(MultipartFile file) {
        File tmpFile;
        try {
            tmpFile = File.createTempFile("import", "xls");
            file.transferTo(tmpFile);
            try (
                InputStream configInput = getClass()
                    .getResourceAsStream("/jxls/daycare-agency.xml");
                InputStream xlsInput = new BufferedInputStream(
                    new FileInputStream(tmpFile))) {
                XLSReader mainReader = ReaderBuilder.buildFromXML(configInput);
                List<DaycareAgency> daycareAgencys = new ArrayList<>();
                Map<String, Object> beans = new HashMap<>();
                beans.put("daycareAgencys", daycareAgencys);
                ReaderConfig.getInstance().setSkipErrors(true);
                mainReader.read(xlsInput, beans);
                daycareAgencys.forEach(daycareAgency -> {
                    LOGGER.debug(
                        "start import "
                            + ToStringBuilder.reflectionToString(daycareAgency));
                    DaycareAgency target = daycareAgencyService
                        .findOne("no", daycareAgency.getNo());
                    if (target != null) {
                        target.setTypeNo(daycareAgency.getTypeNo());
                        target.setPropertyNo(daycareAgency.getPropertyNo());
                        daycareAgencyService.update(target);
                    } else {
                        daycareAgencyService.save(daycareAgency);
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
