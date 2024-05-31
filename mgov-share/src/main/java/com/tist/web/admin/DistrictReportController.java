package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
import com.tist.constant.UrlPattern;
import com.tist.domain.AppType;
import com.tist.domain.Gender;
import com.tist.domain.KpiWeight;
import com.tist.domain.QuartzConfig;
import com.tist.domain.ReportConfig;
import com.tist.repository.spec.AppHelpSpecification;
import com.tist.service.AppHelpService;
import com.tist.service.KpiWeightService;
import com.tist.service.ReportConfigService;
import com.tist.util.ControllerUtils;
import com.tist.util.EnumUtils;

/**
 * 每月案件量化統計表
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.DistrictReportController")
@RequestMapping("/admin/district-report")
public class DistrictReportController {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(DistrictReportController.class);

    private static final String VIEW_INDEX = "/admin/district-report/district-report-index";
    private static final String VIEW_KPI = "/admin/district-report/district-report-kpi";
    private static final String VIEW_ROBOT = "/admin/district-report/district-report-robot";
    private static final String REDIRECT_INDEX = "redirect:index";

    private Map<String, AppType> appTypes;

    @EncodableResource(Gender.class)
    private Map<Gender, String> genders;

    private List<String> years;

    private Map<String, String> eventDays;

    private Map<String, String> startMonths;

    @Resource
    private KpiWeightService kpiWeightService;

    @Resource
    private AppHelpService appHelpService;

    @Resource
    private ReportConfigService reportConfigService;

    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(Model model) {
        AppHelpSpecification.Condition condition = new AppHelpSpecification.Condition();
        model.addAttribute("condition", condition);
        return VIEW_INDEX;
    }

    @PostMapping("print")
    public void print(
        @ModelAttribute("condition") AppHelpSpecification.Condition condition,
        HttpServletResponse response) {

        try (InputStream excelTemplate = DistrictReportController.class
            .getResourceAsStream("/templates/report/district-report.xlsx")) {
            byte[] report = appHelpService.createReport(condition, excelTemplate);
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader(
                "Content-Disposition",
                "attachment;filename=district-report.xlsx");
            try (OutputStream output = response.getOutputStream()) {
                output.write(report);
            }
        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }

    /**
     * 顯示KPI 權重修改畫面
     * 
     * @return
     */
    @GetMapping("kpi")
    public String editKpiWeight(Model model) {
        String year = String.format("%03d", LocalDate.now().getYear() - 1911);
        KpiWeight main = kpiWeightService.findOne("year", year);
        if (null == main) {
            main = kpiWeightService.createDefault(year);
        }
        model.addAttribute("main", main);
        return VIEW_KPI;
    }

    /**
     * 儲存
     * 
     * @param main
     * @return
     */
    @PostMapping(UrlPattern.UPDATE)
    public String update(
        @ModelAttribute("main") KpiWeight main,
        BindingResult result,
        Model model) {
        if (result.hasErrors()) {
            return VIEW_KPI;
        }
        kpiWeightService.update(main);
        return REDIRECT_INDEX;
    }

    /**
     * 查詢指定年度的權重
     * 
     * @param year
     * @return
     */
    @GetMapping("kpi-weight/{year}")
    @ResponseBody
    public KpiWeight findKpiWeightByYear(@PathVariable("year") String year) {
        KpiWeight main = kpiWeightService.findOne("year", year);
        if (main == null) {
            main = kpiWeightService.createDefault(year);
        }
        return main;
    }

    @GetMapping("robot")
    public String editRobot(Model model) {
        String name = ControllerUtils.getLowerHyphen(getClass());
        ReportConfig main = reportConfigService.findOne("name", name);
        if (null == main) {
            main = new ReportConfig();
            main.setName(name);
        }
        if (main.getReceivers().isEmpty()) {
            main.getReceivers().add("");
        }
        if (main.getQuartzConfigs().isEmpty()) {
            main.getQuartzConfigs().add(new QuartzConfig());
        }
        model.addAttribute("main", main);
        return VIEW_ROBOT;
    }

    @PostMapping("robot")
    public String updateRobot(
        @ModelAttribute("main") ReportConfig main,
        BindingResult result) {
        if (result.hasErrors()) {
            return VIEW_ROBOT;
        }
        reportConfigService.update(main);
        return REDIRECT_INDEX;
    }

    @ModelAttribute("appTypes")
    public Map<String, AppType> getAppTypes() {
        if (null == appTypes) {
            appTypes = EnumUtils.getMap(AppType.class);
            appTypes.remove(AppType.預約案件.toString());
        }
        return appTypes;
    }

    @ModelAttribute("genders")
    public Map<Gender, String> getGenders() {
        return genders;
    }

    @ModelAttribute("years")
    public List<String> getYears() {
        if (years == null) {
            years = new ArrayList<>();
            int currentYear = LocalDate.now().getYear();
            for (int year = currentYear - 10; year <= currentYear + 3; year++) {
                years.add(String.format("%03d", year - 1911));
            }
        }
        return years;
    }

    @ModelAttribute("eventDays")
    public Map<String, String> getEventDays() {
        if (null == eventDays) {
            eventDays = new LinkedHashMap<>();
            eventDays.put("last", "最後一");
            IntStream.range(1, 31).forEach(i -> {
                eventDays.put(String.valueOf(i), String.valueOf(i));
            });
        }
        return eventDays;
    }

    @ModelAttribute("startMonths")
    public Map<String, String> getStartMonths() {
        if (null == startMonths) {
            startMonths = new LinkedHashMap<>();
            startMonths.put("same", "當");
            IntStream.range(1, 13).forEach(i -> {
                startMonths.put(String.valueOf(i), String.valueOf(i));
            });
        }
        return startMonths;
    }

}
