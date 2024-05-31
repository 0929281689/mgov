package com.tist.service;

import org.springframework.scheduling.annotation.Async;
import org.springframework.web.multipart.MultipartFile;

/**
 * 托育養護機構匯入處理
 * 
 * @author Franky
 *
 */
public interface DaycareAgencyImportService {
    /**
     * 匯入托育養護機構代碼表(Excel檔)
     * 
     * @param file
     */
    @Async
    void importFile(MultipartFile file);
}
