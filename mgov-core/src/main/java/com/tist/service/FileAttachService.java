package com.tist.service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.tist.domain.FileAttach;

/**
 * 附件處理
 * 
 * @author Franky
 *
 */
public interface FileAttachService extends CrudService<FileAttach, String> {

    /**
     * 將上傳的檔案儲存成FileAttach
     * 
     * @param file
     * @return
     */
    FileAttach save(MultipartFile file);

    /**
     * 將上傳的檔案儲存
     * 
     * @param file
     * @return
     */
    FileAttach saveFile(MultipartFile file);

    /**
     * 取得單筆檔案
     * 
     * @param id
     * @return
     */
    FileAttach getOne(String id);

    /**
     * 更新檔案
     * 
     * @param sources
     *            來源檔案集合
     * @param targets
     *            目標檔案集合
     */
    void update(List<FileAttach> sources, List<FileAttach> targets);
}
