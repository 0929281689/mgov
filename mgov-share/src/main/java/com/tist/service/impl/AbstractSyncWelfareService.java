package com.tist.service.impl;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Stream;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.tist.bean.sftp.SftpConfig;
import com.tist.service.SyncWelfareService;
import com.tist.util.SftpHelper;

public abstract class AbstractSyncWelfareService implements SyncWelfareService {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(AbstractSyncWelfareService.class);

    @Override
    public void execute(SftpConfig config) {
        SftpHelper helper = new SftpHelper(config);
        List<String> files = helper.download();
        files.forEach(fileName -> {
            Charset charset = Charset.forName(config.getCharset());
            try (Stream<String> stream = Files.lines(Paths.get(fileName), charset)) {
                stream.forEach(this::importLine);
            } catch (Exception e) {
                LOGGER.error(e.getLocalizedMessage(), e);
            } finally {
                try {
                    FileUtils.forceDelete(new File(fileName));
                } catch (IOException e) {
                    LOGGER.error(e.getLocalizedMessage(), e);
                }
            }
        });
    }

    protected abstract void importLine(String line);
}
