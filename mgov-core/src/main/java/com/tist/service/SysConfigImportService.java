package com.tist.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.web.multipart.MultipartFile;

/**
 * 處理中央代碼檔匯入
 * 
 * @author Franky
 */
public interface SysConfigImportService {

    /**
     * 匯入中央代碼表(Excel檔)
     * 
     * @param file
     */
    @Async
    void importFile(MultipartFile file);
}
