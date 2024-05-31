package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.LinkedHashMap;
import java.util.List;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.CountryCode;
import com.tist.domain.CountryType;
import com.tist.domain.FileAttach;
import com.tist.service.CountryCodeImportService;
import com.tist.service.CountryCodeService;
import com.tist.service.LocaleMessageService;
import com.tist.util.EnumUtils;

/**
 * 縣市管理
 * 
 * @author Andy
 */
@Controller("adminCountryCodeController")
@RequestMapping("/admin/country-code")
public class CountryCodeController {

    private static final Logger LOGGER = LoggerFactory.getLogger(CountryCodeController.class);

    private static final String VIEW_INDEX = "/admin/country-code/country-code-index";
    private static final String VIEW_INPUT = "/admin/country-code/country-code-input";
    private static final String VIEW_IMPORT = "/admin/country-code/country-code-import";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource(name = "CountryCodeServiceImpl")
    private CountryCodeService countryCodeService;

    @Resource
    private CountryCodeImportService countryCodeImportService;

    @Resource
    private LocaleMessageService localeMessageService;

    private Map<String, CountryType> types = null;
    private Map<String, String> disables = null;
    private List<CountryCode> countryCodeList = null;

    @ModelAttribute("types")
    public Map<String, CountryType> getTypes() {
        if (types == null) {
            types = EnumUtils.getMap(CountryType.class);
        }
        return types;
    }

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == disables) {
            disables = new LinkedHashMap<String, String>();
            disables.put("true", localeMessageService.getMessage("admin.config.disabled-yes"));
        }
        return disables;
    }

    @ModelAttribute("countryCodeList")
    public List<CountryCode> getCountryCodeList() {
        if (null == countryCodeList) {
            countryCodeList = countryCodeService.findByType(CountryType.縣市);
        }
        return countryCodeList;
    }

    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        Page<CountryCode> page = countryCodeService.queryAll(queryContext);
        model.addAttribute("page", page);

        return VIEW_INDEX;
    }

    @RequestMapping(value = UrlPattern.EDIT, method = RequestMethod.GET)
    public String update(CountryCode countryCode, Model model) {
        model.addAttribute("countryCode", countryCodeService.findOne(countryCode.getId()));
        return VIEW_INPUT;
    }

    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    public String doUpdate(
        @Valid @ModelAttribute("countryCode") CountryCode countryCode,
        BindingResult result,
        Model model) {
        if (countryCodeService.findByIdNotAndCode(countryCode.getId(), countryCode.getCode())
            .size() > 0) {
            result.rejectValue("code", "admin.error.code-already-exists");
        }
        if (result.hasErrors()) {
            return VIEW_INPUT;
        }
        countryCodeService.save(countryCode);
        return REDIRECT_INDEX;
    }

    @RequestMapping(value = UrlPattern.ADD, method = RequestMethod.GET)
    public String add(CountryCode countryCode, Model model) {
        return VIEW_INPUT;
    }

    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    public String save(@Valid CountryCode countryCode, BindingResult result, Model model) {

        if (countryCodeService.findByCode(countryCode.getCode()).size() > 0) {
            result.rejectValue("code", "admin.error.code-already-exists");
        }
        if (result.hasErrors()) {
            return VIEW_INPUT;
        }
        countryCodeService.save(countryCode);
        return REDIRECT_INDEX;
    }

    @RequestMapping(UrlPattern.EXPORT)
    public void export(
        @ModelAttribute("queryContext") QueryContext queryContext,
        HttpServletResponse response) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }

        try (InputStream excelTemplate = CountryCodeController.class
            .getResourceAsStream("/jxls/country-code.xlsx")) {
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader("Content-Disposition", "attachment;filename=country-code.xlsx");
            try (OutputStream output = response.getOutputStream();
                InputStream input = countryCodeService
                    .createListReport(queryContext.getConditions(), excelTemplate)) {
                IOUtils.copy(input, output);
                response.flushBuffer();
            }

        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }

    @RequestMapping(value = UrlPattern.IMPORT, method = RequestMethod.GET)
    public String showImport(Model model) {
        model.addAttribute("file", new FileAttach());
        return VIEW_IMPORT;
    }

    @RequestMapping(value = UrlPattern.IMPORT, method = RequestMethod.POST)
    public String importFile(@ModelAttribute("file") FileAttach file, Model model) {
        countryCodeImportService.importFile(file.getFile());
        return VIEW_IMPORT;
    }

    /**
     * 依照parent_id尋找資料
     * 
     * @param countryCode
     * @return
     */
    @RequestMapping(value = "/findByParentId", method = RequestMethod.POST)
    @ResponseBody
    public List<CountryCode> findByParentId(CountryCode countryCode) {
        return countryCodeService.findByParentId(countryCode.getParent().getId());
    }

    @RequestMapping(value = UrlPattern.DELETE, method = RequestMethod.GET)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        CountryCode target = countryCodeService.delete(id);
        return target != null;
    }

    /**
     * 查詢指定上層行政區代碼的行政區資訊
     * 
     * @param parentId
     * @return
     */
    @RequestMapping(value = UrlPattern.QUERY, method = RequestMethod.POST)
    @ResponseBody
    public List<CountryCode> query(
        @RequestParam(value = "parentId", required = false) String parentId) {
        return countryCodeService.findByParentIdOrderBySort(parentId);
    }

    @RequestMapping(value = "queryByCode", method = RequestMethod.POST)
    @ResponseBody
    public List<CountryCode> queryByCode(
        @RequestParam(value = "code", required = false) String code) {

        return countryCodeService.findByParentCode(code);
    }
}
