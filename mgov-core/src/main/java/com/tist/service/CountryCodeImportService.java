package com.tist.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.web.multipart.MultipartFile;

/**
 * 處理縣市代碼表匯入
 * 
 * @author Franky
 *
 */
public interface CountryCodeImportService {

    /**
     * 匯入縣市代碼表(Excel檔)
     * 
     * @param file
     */
    @Async
    void importFile(MultipartFile file);
}
