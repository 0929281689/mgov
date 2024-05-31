package com.tist.util;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.tist.bean.sftp.SftpConfig;

/**
 * SFTP小幫手
 * 
 * @author Franky
 */
public class SftpHelper {

    private static final Logger LOGGER = LoggerFactory.getLogger(SftpHelper.class);

    private SftpConfig config;

    public SftpHelper(SftpConfig config) {
        this.config = config;
    }

    public List<String> download() {
        return download(System.getProperty("java.io.tmpdir"));
    }

    /**
     * 下載檔案到指定路徑
     * 
     * @param dstPath
     *            下載的路徑
     * @return
     */
    public List<String> download(String dstPath) {
        File dstDir = new File(dstPath);
        prepareDstPath(dstDir);

        List<String> files = new ArrayList<>();
        Session session = null;
        Channel channel = null;
        JSch jsch = new JSch();
        try {
            session = jsch
                .getSession(config.getUsername(), config.getHost(), config.getPort());
            session.setPassword(config.getPassword());
            java.util.Properties prop = new java.util.Properties();
            prop.put("StrictHostKeyChecking", "no");
            session.setConfig(prop);
            session.connect();
            channel = session.openChannel("sftp");
            channel.connect();
            ChannelSftp channelSftp = (ChannelSftp) channel;
            channelSftp.cd(config.getPath());

            List<ChannelSftp.LsEntry> list = channelSftp.ls(config.getFilter());

            for (ChannelSftp.LsEntry entry : list) {
                File dstFile = new File(dstDir, entry.getFilename());
                String downloadFile = dstFile.getAbsolutePath();
                channelSftp.get(entry.getFilename(), downloadFile);
                if (dstFile.exists()) {
                    files.add(downloadFile);
                }
            }
            channel.disconnect();
            session.disconnect();
        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
            throw new RuntimeException(e);
        } finally {
            ResourceTool.close(channel, "disconnect");
            ResourceTool.close(session, "disconnect");
        }

        return files;
    }

    private void prepareDstPath(File dstDir) {
        if (!dstDir.isDirectory() && !dstDir.exists()) {
            try {
                FileUtils.forceMkdir(dstDir);
            } catch (IOException e) {
                LOGGER.error(e.getLocalizedMessage(), e);
                throw new RuntimeException(e);
            }
        }
    }

    public SftpConfig getConfig() {
        return config;
    }

    public void setConfig(SftpConfig config) {
        this.config = config;
    }

}
