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

import com.tist.bean.District;
import com.tist.domain.CountryCode;
import com.tist.domain.CountryType;
import com.tist.repository.CountryCodeRepository;
import com.tist.service.CountryCodeImportService;

@Service("countryCodeImportService")
public class CountryCodeImportServiceImpl implements CountryCodeImportService {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(CountryCodeImportServiceImpl.class);

    @Resource
    private CountryCodeRepository repository;

    @Override
    public void importFile(MultipartFile file) {
        File tmpFile;
        try {
            tmpFile = File.createTempFile("import", "xls");
            file.transferTo(tmpFile);
            try (
                InputStream configInput = getClass()
                    .getResourceAsStream("/jxls/country-code.xml");
                InputStream xlsInput = new BufferedInputStream(
                    new FileInputStream(tmpFile))) {
                XLSReader mainReader = ReaderBuilder.buildFromXML(configInput);
                List<District> districts = new ArrayList<>();
                Map<String, Object> beans = new HashMap<>();
                beans.put("districts", districts);
                ReaderConfig.getInstance().setSkipErrors(true);
                mainReader.read(xlsInput, beans);
                districts.forEach(district -> {
                    LOGGER.debug(
                        "start import " + ToStringBuilder.reflectionToString(district));

                    CountryCode city = repository.findOne("code", district.getCityCode());
                    if (null == city) {
                        city = new CountryCode();
                    }
                    city.setCode(district.getCityCode());
                    city.setName(district.getCityName());
                    city.setType(CountryType.縣市);
                    city.setSort(district.getSort());
                    city = repository.save(city);

                    CountryCode town = repository.findOne("code", district.getTownCode());
                    if (null == town) {
                        town = new CountryCode();
                    }
                    town.setCode(district.getTownCode());
                    town.setName(district.getTownName());
                    town.setZip(district.getTownZip());
                    town.setType(CountryType.鄉鎮區);
                    town.setParent(city);
                    town.setSort(district.getSort());
                    town = repository.save(town);

                    CountryCode village = repository
                        .findOne("code", district.getVillageCode());
                    if (null == village) {
                        village = new CountryCode();
                    }
                    village.setCode(district.getVillageCode());
                    village.setName(district.getVillageName());
                    village.setType(CountryType.村里);
                    village.setParent(town);
                    village.setSort(district.getSort());
                    village = repository.save(village);
                });
                FileUtils.forceDelete(tmpFile);

                LOGGER.debug("import complete");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
