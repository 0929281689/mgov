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
import com.tist.domain.AppStatus;
import com.tist.domain.Qanda;
import com.tist.service.QandaService;

/**
 * 常見問題
 * 
 * @author Andy
 */
@Controller("adminQandaController")
@RequestMapping("/admin/qanda")
public class QandaController {
    private static final Logger LOGGER = LoggerFactory.getLogger(QandaController.class);

    private static final String VIEW_INDEX = "/admin/qanda/qanda-index";
    private static final String VIEW_EDIT = "/admin/qanda/qanda-update";
    private static final String VIEW_ADD = "/admin/qanda/qanda-add";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource(name = "qandaService")
    QandaService qandaService;

    private Map<String, String> disables = null;

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == disables) {
            disables = new LinkedHashMap<String, String>();
            disables.put("true", "是");
        }
        return disables;
    }

    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        Page<Qanda> page = qandaService.queryAll(queryContext);
        model.addAttribute("page", page);

        return VIEW_INDEX;
    }

    @RequestMapping(value = UrlPattern.EDIT, method = RequestMethod.GET)
    public String update(Qanda qanda, Model model) {
        model.addAttribute("qanda", qandaService.findOne(qanda.getId()));
        return VIEW_EDIT;
    }

    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    public String doUpdate(@Valid Qanda qanda, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("qanda", qanda);
            return VIEW_EDIT;
        }
        qanda.setStatus(AppStatus.待審中);
        qandaService.save(qanda);

        return REDIRECT_INDEX;
    }

    @RequestMapping(value = UrlPattern.ADD, method = RequestMethod.GET)
    public String add(Qanda qanda, Model model) {
        model.addAttribute("qanda", qanda);
        return VIEW_ADD;
    }

    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    public String doAdd(@Valid Qanda qanda, BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("qanda", qanda);
            return VIEW_ADD;
        }
        qanda.setStatus(AppStatus.待審中);
        qandaService.save(qanda);

        return REDIRECT_INDEX;
    }

    /**
     * 刪除
     * 
     * @param id
     *            主檔識別碼
     * @return
     */
    @RequestMapping(value = UrlPattern.DELETE, method = RequestMethod.GET)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        Qanda target = qandaService.delete(id);
        return target != null;
    }

    @RequestMapping(UrlPattern.EXPORT)
    public void export(
        @ModelAttribute("queryContext") QueryContext queryContext,
        HttpServletResponse response) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }

        try (InputStream excelTemplate = CountryCodeController.class
            .getResourceAsStream("/jxls/qanda.xlsx")) {
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader("Content-Disposition", "attachment;filename=qanda.xlsx");
            try (OutputStream output = response.getOutputStream();
                InputStream input = qandaService
                    .createListReport(queryContext.getConditions(), excelTemplate)) {
                IOUtils.copy(input, output);
                response.flushBuffer();
            }

        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }
}
