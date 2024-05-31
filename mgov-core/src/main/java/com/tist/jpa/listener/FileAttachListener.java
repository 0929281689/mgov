package com.tist.jpa.listener;

import java.io.File;
import java.io.IOException;

import javax.persistence.PostRemove;

import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tist.config.TistAdminConfig;
import com.tist.domain.FileAttach;
import com.tist.util.SpringUtils;

/**
 * 處理資料庫關聯的上傳檔案刪除
 * 
 * @author Franky
 */
public class FileAttachListener {

    private static final Logger LOGGER = LoggerFactory.getLogger(FileAttachListener.class);

    @PostRemove
    public void removeFile(FileAttach fileAttach) {
        if (!StringUtils.isEmpty(fileAttach.getPath())) {
            try {
                TistAdminConfig config = SpringUtils.getBean(TistAdminConfig.class);
                FileUtils.forceDelete(new File(config.getUpload(), fileAttach.getPath()));
            } catch (IOException e) {
                LOGGER.debug(e.getLocalizedMessage());
            }
        }
    }
}
