package com.tist.web.admin;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URLEncoder;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.config.TistAdminConfig;
import com.tist.domain.FileAttach;
import com.tist.service.FileAttachService;

/**
 * 檔案下載
 * 
 * @author Franky
 */
@Controller("adminAttachController")
@RequestMapping("/admin/attach")
public class AttachController {

    private static final Logger LOGGER = LoggerFactory.getLogger(AttachController.class);

    @Resource(name = "fileAttachService")
    private FileAttachService fileAttachService;

    @Resource
    private TistAdminConfig config;

    @RequestMapping(value = "{id}")
    public void download(@PathVariable("id") String id, HttpServletResponse response) {
        FileAttach attach = fileAttachService.getOne(id);
        if (attach != null && !StringUtils.isEmpty(attach.getPath())) {
            File source = new File(config.getUpload(), attach.getPath());
            try (InputStream input = new FileInputStream(source);
                OutputStream output = response.getOutputStream()) {
                String basename = attach.getName();
                if (!StringUtils.endsWith(basename, attach.getExtension())) {
                    basename += "." + attach.getExtension();
                }
                response.setContentType(attach.getContentType());
                response.setHeader("Content-Disposition",
                    "attachment;filename=" + URLEncoder.encode(basename, "UTF-8"));
                IOUtils.copy(input, output);
                response.flushBuffer();
            } catch (Exception e) {
                LOGGER.debug(e.getLocalizedMessage());
            }
        }
    }

    @RequestMapping(value = "/findOne", method = RequestMethod.POST)
    @ResponseBody
    public FileAttach findOne(String id) {
        return fileAttachService.findOne(id);
    }
}
