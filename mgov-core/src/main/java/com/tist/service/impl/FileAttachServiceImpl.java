package com.tist.service.impl;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import com.tist.config.TistAdminConfig;
import com.tist.domain.FileAttach;
import com.tist.repository.FileAttachRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.FileAttachService;

/**
 * 附件處理實作
 * 
 * @author Franky
 *
 */
@Transactional
@Service("fileAttachService")
public class FileAttachServiceImpl extends CrudServiceImpl<FileAttach, String>
    implements FileAttachService {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(FileAttachServiceImpl.class);

    private FileAttachRepository repository;

    @Resource
    private TistAdminConfig admin;

    @Resource
    public void setRepository(FileAttachRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public FileAttach saveFile(MultipartFile file) {
        if (null == file) {
            return null;
        }

        if (0L == file.getSize()) {
            return null;
        }

        FileAttach attach = new FileAttach();
        attach.setName(file.getOriginalFilename());
        attach.setContentType(file.getContentType());
        attach.setExtension(StringUtils.getFilenameExtension(file.getOriginalFilename()));

        File root = new File(admin.getUpload());
        LocalDate now = LocalDate.now();
        String subDir = String.format("%04d/%02d", now.getYear(), now.getMonthValue());
        File saveDir = new File(root, subDir);
        if (!saveDir.isDirectory()) {
            saveDir.mkdirs();
        }

        String targetBasename = StringUtils.replace(UUID.randomUUID().toString(), "-", "")
            + "."
            + attach.getExtension();
        File targetFile = new File(saveDir, targetBasename);
        try {
            file.transferTo(targetFile);
            attach.setPath(subDir + "/" + targetBasename);
        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage());
            throw new RuntimeException(e);
        }

        return attach;
    }

    @Override
    public FileAttach save(MultipartFile file) {
        FileAttach target = saveFile(file);
        if (target != null) {
            target = repository.save(target);
        }
        return target;
    }

    @Override
    public FileAttach update(FileAttach source) {
        FileAttach target = null;
        if (null == source) {
            return target;
        }
        if (!StringUtils.isEmpty(source.getId())) {
            target = repository.findOne(source.getId());
            if (source.getFile() != null && !source.getFile().isEmpty()) {
                File oldFile = new File(admin.getUpload(), target.getPath());
                try {
                    FileUtils.forceDelete(oldFile);
                } catch (IOException e) {
                    LOGGER.debug(e.getLocalizedMessage());
                }
                FileAttach tmp = saveFile(source.getFile());
                if (tmp != null) {
                    target.setName(tmp.getName());
                    target.setContentType(tmp.getContentType());
                    target.setExtension(tmp.getExtension());
                    target.setPath(tmp.getPath());
                    target = repository.save(target);
                }
            } else if (source.isDeleted()) {
                repository.delete(target);
                // target = null;
                target.setDeleted(true);
            }
        } else {
            FileAttach tmp = saveFile(source.getFile());
            if (tmp != null) {
                target = repository.save(tmp);
            }
        }

        return target;
    }

    @Override
    public FileAttach getOne(String id) {
        return repository.getOne(id);
    }

    @Override
    public FileAttach fetchAndUpdateBy(FileAttach source) {
        return source;
    }

    @Override
    public void update(List<FileAttach> sources, List<FileAttach> targets) {
        for (FileAttach source : sources) {
            FileAttach result = update(source);
            if (null == result) {
                continue;
            }
            if (result.isDeleted()) {
                if (targets.contains(result)) {
                    targets.remove(result);
                }
            } else {
                if (!targets.contains(result)) {
                    targets.add(result);
                }
            }
        }

    }

}
