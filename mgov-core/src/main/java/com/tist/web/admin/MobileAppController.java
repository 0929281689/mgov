package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.annotation.EncodableResource;
import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.MobileApp;
import com.tist.domain.MobileAppType;
import com.tist.service.FileAttachService;
import com.tist.service.MobileAppService;

/**
 * App封裝檔管理
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.MobileAppController")
@RequestMapping("/admin/mobile-app")
public class MobileAppController {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(MobileAppController.class);

    private static final String VIEW_INDEX = "/admin/mobile-app/mobile-app-index";
    private static final String VIEW_INPUT = "/admin/mobile-app/mobile-app-input";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource
    private MobileAppService mobileAppService;

    @Resource
    private FileAttachService fileAttachService;

    @EncodableResource(MobileAppType.class)
    private Map<String, MobileAppType> types;

    @ModelAttribute("types")
    public Map<String, MobileAppType> getTypes() {
        return types;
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
    public String index(
        @ModelAttribute("queryContext") QueryContext queryContext,
        Model model) {
        QueryContext context = (null != queryContext) ? queryContext : new QueryContext();
        Page<MobileApp> page = mobileAppService.queryAll(context);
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

        try (InputStream excelTemplate = MobileAppController.class
            .getResourceAsStream("/jxls/mobile-app.xlsx")) {
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response
                .setHeader("Content-Disposition", "attachment;filename=mobile-app.xlsx");
            try (OutputStream output = response.getOutputStream();
                InputStream input = mobileAppService
                    .createListReport(context.getConditions(), excelTemplate)) {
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
    @GetMapping(UrlPattern.ADD)
    public String add(Model model) {
        MobileApp main = new MobileApp();
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /**
     * 儲存
     * 
     * @param mobile-app
     *            單位資料
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @PostMapping(UrlPattern.SAVE)
    public String save(
        @ModelAttribute("main") MobileApp main,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            mobileAppService.save(main);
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
    @GetMapping(UrlPattern.EDIT)
    public String edit(@PathVariable("id") String id, Model model) {
        MobileApp main = mobileAppService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /**
     * 更新資料
     * 
     * @param mobile-app
     *            單位資料
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @PostMapping(UrlPattern.UPDATE)
    public String update(
        @ModelAttribute("main") MobileApp main,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            mobileAppService.update(main);
        }
        return viewName;
    }

    /**
     * 刪除
     * 
     * @param id
     *            主檔識別碼
     * @return
     */
    @GetMapping(UrlPattern.DELETE)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        MobileApp target = mobileAppService.delete(id);
        return target != null;
    }

}
