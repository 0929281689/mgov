package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.DownloadFile;
import com.tist.service.DownloadFileService;
import com.tist.service.FileAttachService;
import com.tist.service.LocaleMessageService;

/**
 * 檔案下載
 * 
 * @author Franky
 */
@Controller("adminDownloadFileController")
@RequestMapping("/admin/download-file")
public class DownloadFileController {

    private static final Logger LOGGER = LoggerFactory.getLogger(DownloadFileController.class);

    private static final String VIEW_INDEX = "/admin/download-file/download-file-index";
    private static final String VIEW_INPUT = "/admin/download-file/download-file-input";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource(name = "downloadFileService")
    private DownloadFileService downloadFileService;

    @Resource(name = "fileAttachService")
    private FileAttachService fileAttachService;

    @Resource
    private LocaleMessageService localeMessageService;

    /** 停用選項 */
    private Map<String, String> disables = null;

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == disables) {
            disables = new LinkedHashMap<>();
            disables.put("true", localeMessageService.getMessage("admin.config.disabled-yes"));
        }
        return disables;
    }

    /**
     * 預設畫面
     * 
     * @param queryContext
     *            查詢相關設定
     * @param model
     * @return
     */
    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {

        QueryContext context = (null != queryContext) ? queryContext : new QueryContext();
        Page<DownloadFile> page = downloadFileService.queryAll(context);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /**
     * 匯出
     * 
     * @param queryContext
     *            查詢相關設定
     * @param response
     */
    @RequestMapping(UrlPattern.EXPORT)
    public void export(
        @ModelAttribute("queryContext") QueryContext queryContext,
        HttpServletResponse response) {

        QueryContext context = (null != queryContext) ? queryContext : new QueryContext();

        try (InputStream excelTemplate = DownloadFileController.class
            .getResourceAsStream("/jxls/download-file.xlsx")) {
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader("Content-Disposition", "attachment;filename=download-file.xlsx");
            try (OutputStream output = response.getOutputStream();
                InputStream input = downloadFileService.createListReport(context.getConditions(),
                    excelTemplate)) {
                IOUtils.copy(input, output);
                response.flushBuffer();
            }

        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }

    /**
     * 新增畫面
     * 
     * @param model
     * @return
     */
    @RequestMapping(value = UrlPattern.ADD, method = RequestMethod.GET)
    public String add(Model model) {
        DownloadFile downloadFile = new DownloadFile();
        model.addAttribute("downloadFile", downloadFile);
        return VIEW_INPUT;
    }

    /**
     * 儲存
     * 
     * @param downloadFile
     *            下載檔案資料
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    public String save(
        @Valid @ModelAttribute("downloadFile") DownloadFile downloadFile,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            downloadFileService.save(downloadFile);
        }
        return viewName;
    }

    /**
     * 編輯畫面
     * 
     * @param id
     *            主檔識別碼
     * @param model
     * @return
     */
    @RequestMapping(value = UrlPattern.EDIT, method = RequestMethod.GET)
    public String edit(@PathVariable("id") String id, Model model) {
        DownloadFile downloadFile = downloadFileService.findOne(id);
        model.addAttribute("downloadFile", downloadFile);
        return VIEW_INPUT;
    }

    /**
     * 更新資料
     * 
     * @param downloadFile
     *            下載檔案資料
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    public String update(
        @Valid @ModelAttribute("downloadFile") DownloadFile downloadFile,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            downloadFileService.update(downloadFile);
        }
        return viewName;
    }

    /**
     * 刪除資料
     * 
     * @param id
     *            主檔識別碼
     * @return
     */
    @RequestMapping(value = UrlPattern.DELETE, method = RequestMethod.GET)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        DownloadFile target = downloadFileService.delete(id);
        return target != null;
    }
}
