package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.annotation.EncodableResource;
import com.tist.annotation.SysConfigResource;
import com.tist.bean.QueryContext;
import com.tist.constant.MainConfig;
import com.tist.constant.UrlPattern;
import com.tist.domain.AppHelp;
import com.tist.domain.FileAttach;
import com.tist.domain.Gender;
import com.tist.domain.QuestionnaireMain;
import com.tist.domain.SysConfig;
import com.tist.security.SecurityContext;
import com.tist.service.LazyProcessService;
import com.tist.service.PublicServantService;
import com.tist.service.QuestionnaireMainService;
import com.tist.service.SysConfigService;
import com.tist.util.ControllerUtils;
import com.tist.util.PermitHelper;

import fr.opensagres.xdocreport.document.IXDocReport;
import fr.opensagres.xdocreport.document.registry.XDocReportRegistry;
import fr.opensagres.xdocreport.template.IContext;
import fr.opensagres.xdocreport.template.TemplateEngineKind;

/**
 * 流程基礎Controller
 * 
 * @author Franky
 *
 * @param <S>
 *            流程Service
 * @param <T>
 *            申請案
 */
public abstract class ProcessController<S extends LazyProcessService<T>, T extends AppHelp> {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProcessController.class);
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource
    private PublicServantService publicServantService;

    @Resource
    private SysConfigService sysConfigService;

    @Resource
    private QuestionnaireMainService questionnaireMainService;

    @EncodableResource(Gender.class)
    private Map<String, Gender> genders;

    @SysConfigResource(MainConfig.SWIS_Z1_LIVESTS)
    private Map<String, String> liveStatuses;

    @SysConfigResource(MainConfig.SWIS_Z1_PAYTYPE)
    private Map<String, String> payTypes;

    @SysConfigResource(MainConfig.SWIS_Z1_MARRY)
    private Map<String, String> marrys;

    @SysConfigResource(MainConfig.SWIS_Z1_EDU)
    private Map<String, String> eduLevels;

    @SysConfigResource(MainConfig.SWIS_Z1_NATION)
    private Map<String, String> nateCodes;

    private S service;

    /** mvc view index name */
    private String viewIndex;

    /** mvc view input name */
    private String viewInput;

    @ModelAttribute("questionnaire")
    public QuestionnaireMain getQuestionnaire() {
        return questionnaireMainService.findOne("402894c457656c03015765775a8f0000");
    }

    public ProcessController() {
        setViewIndex(ControllerUtils.getAdminViewIndex(getClass()));
        setViewInput(ControllerUtils.getAdminViewInput(getClass()));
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
        Page<T> page = service.queryAll(context);
        model.addAttribute("page", page);

        return getViewIndex();
    }

    /**
     * 新增畫面
     * 
     * @param model
     * @return
     */
    @GetMapping(UrlPattern.ADD)
    public String add(Model model) {
        T main = prepareDefault();
        prepareDefaultAttachs(main);
        model.addAttribute("main", main);
        return getViewInput();
    }

    /**
     * 準備預設的附件名稱
     * 
     * @param main
     * @return
     */
    protected T prepareDefaultAttachs(T main) {
        List<SysConfig> configs = sysConfigService.findAllByParentsNo(MainConfig.APP_ATTACH,
            ControllerUtils.getUpperUnderscore(getClass()));

        main.getAttachs().addAll(configs.stream().map(config -> {
            FileAttach attach = new FileAttach();
            attach.setName(config.getName());
            return attach;
        }).collect(Collectors.toList()));

        return main;
    }

    /**
     * 新增時設定預設的Entity，純粹畫面呈現用
     * 
     * @return
     */
    protected abstract T prepareDefault();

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
        T main = service.findOne(id);
        Objects.requireNonNull(main);
        model.addAttribute("main", main);
        return getViewInput();
    }

    @PostMapping(UrlPattern.SAVE)
    public String save(@Valid @ModelAttribute("main") T main, BindingResult bindingResult) {
        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = getViewInput();
        } else {
            service.save(main);
        }
        return viewName;
    }

    /**
     * 更新資料
     * 
     * @param main
     *            申請資料
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @PostMapping(UrlPattern.UPDATE)
    public String update(@Valid @ModelAttribute("main") T main, BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = getViewInput();
        } else {
            service.update(main);
        }
        return viewName;
    }

    /**
     * 儲存並送件
     * 
     * @param main
     * @param bindingResult
     * @return
     */
    @PostMapping("send-township-office")
    public String sendToTownshipOffice(
        @Valid @ModelAttribute("main") T main,
        BindingResult bindingResult) {
        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = getViewInput();
        } else {
            service.sendToTownshipOffice(main);
        }
        return viewName;
    }

    /**
     * 公所初審同意
     * 
     * @param main
     * @param bindingResult
     * @return
     */
    @PostMapping("township-office-agree")
    public String townshipOfficeAgree(
        @Valid @ModelAttribute("main") T main,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = getViewInput();
        } else {
            service.townshipOfficeAgree(main);
        }
        return viewName;
    }

    /**
     * 公所退件
     * 
     * @param main
     * @param bindingResult
     * @return
     */
    @PostMapping("township-office-reject")
    public String townshipOfficeReject(
        @Valid @ModelAttribute("main") T main,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = getViewInput();
        } else {
            service.townshipOfficeReject(main);
        }
        return viewName;
    }

    /**
     * 拋轉
     * 
     * @param main
     * @param bindingResult
     * @return
     */
    @PostMapping("send-central-gov")
    public String sendCentralGov(
        @Valid @ModelAttribute("main") T main,
        BindingResult bindingResult) {
        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = getViewInput();
        } else {
            service.sendCentralGov(main);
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
        T target = service.delete(id);
        return target != null;
    }

    /**
     * 繼承的Controller如果需要在報表資料來源作額外的設定時使用
     * 
     * @param context
     */
    protected void additionalContextSetting(T main, IContext context) {

    }

    @GetMapping(UrlPattern.REPORT)
    public void report(@PathVariable("id") String id, HttpServletResponse response) {
        String basename = ControllerUtils.getLowerHyphen(getClass());
        try (
            InputStream odtTemplate = ProcessController.class
                .getResourceAsStream("/templates/report/" + basename + ".odt");
            OutputStream output = response.getOutputStream()) {
            IXDocReport report = XDocReportRegistry.getRegistry().loadReport(odtTemplate,
                TemplateEngineKind.Freemarker);
            IContext context = report.createContext();
            T main = service.findOne(id);
            context.put("main", main);

            additionalContextSetting(main, context);

            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader("Content-Disposition",
                "attachment;filename=" + main.getAppNo() + ".odt");
            report.process(context, output);
        } catch (Exception e) {
            LOGGER.debug(e.getLocalizedMessage());
        }
    }

    @ModelAttribute("genders")
    public Map<String, Gender> getGenders() {
        return genders;
    }

    @ModelAttribute("permitHelper")
    public PermitHelper getPermitHelper() {
        return publicServantService.findPermitHelperByUser(SecurityContext.getUser());
    }

    @ModelAttribute("liveStatuses")
    public Map<String, String> getLiveStatuses() {
        return liveStatuses;
    }

    @ModelAttribute("payTypes")
    public Map<String, String> getPayTypes() {
        return payTypes;
    }

    @ModelAttribute("marrys")
    public Map<String, String> getMarrys() {
        return marrys;
    }

    @ModelAttribute("eduLevels")
    public Map<String, String> getEduLevels() {
        return eduLevels;
    }

    @ModelAttribute("nateCodes")
    public Map<String, String> getNateCodes() {
        return nateCodes;
    }

    public void setService(S service) {
        this.service = service;
    }

    public S getService() {
        return service;
    }

    public String getViewIndex() {
        return viewIndex;
    }

    public void setViewIndex(String viewIndex) {
        this.viewIndex = viewIndex;
    }

    public String getViewInput() {
        return viewInput;
    }

    public void setViewInput(String viewInput) {
        this.viewInput = viewInput;
    }

}
