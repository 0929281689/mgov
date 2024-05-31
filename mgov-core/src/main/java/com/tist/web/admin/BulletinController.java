package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;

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
import com.tist.domain.Bulletin;
import com.tist.domain.FileAttach;
import com.tist.security.SecurityContext;
import com.tist.service.BulletinService;
import com.tist.service.DepartmentService;
import com.tist.service.FileAttachService;
import com.tist.util.AuthorityHelper;

/**
 * 公告資訊
 * 
 * @author Andy
 */
@Controller("adminBulletinController")
@RequestMapping("/admin/bulletin")
public class BulletinController {
    private static final Logger LOGGER = LoggerFactory.getLogger(BulletinController.class);

    private static final String VIEW_INDEX = "/admin/bulletin/bulletin-index";
    private static final String VIEW_INPUT = "/admin/bulletin/bulletin-input";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource(name = "bulletinService")
    private BulletinService bulletinService;
    @Resource(name = "fileAttachService")
    private FileAttachService fileAttachService;
    @Resource
    private DepartmentService departmentService;

    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(@ModelAttribute("queryContext") QueryContext queryContext, Model model) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        // 自己單位只能查到單位下的資料
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        queryContext.getRawConditions().put("ge-depart.left", helper.getDepartmentLeft());
        queryContext.getRawConditions().put("le-depart.left", helper.getDepartmentRight());

        Page<Bulletin> page = bulletinService.queryAll(queryContext);
        model.addAttribute("page", page);

        return VIEW_INDEX;
    }

    @RequestMapping(value = UrlPattern.ADD, method = RequestMethod.GET)
    public String add(Model model) {
        Bulletin bulletin = new Bulletin();
        bulletin.setDepart(SecurityContext.getUser().getDepartment());
        model.addAttribute("bulletin", bulletin);
        return VIEW_INPUT;
    }

    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    public String doAdd(@Valid Bulletin bulletin, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("bulletin", bulletin);
            return VIEW_INPUT;
        }
        bulletin.setStatus(AppStatus.待審中);
        bulletinService.save(bulletin);

        return REDIRECT_INDEX;
    }

    @RequestMapping(value = UrlPattern.EDIT, method = RequestMethod.GET)
    public String update(Bulletin bulletin, Model model) {
        bulletin = bulletinService.findOne(bulletin.getId());

        model.addAttribute("bulletin", bulletin);
        return VIEW_INPUT;
    }

    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    public String doUpdate(@Valid Bulletin bulletin, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("bulletin", bulletin);
            return VIEW_INPUT;
        }
        bulletin.setStatus(AppStatus.待審中);
        bulletinService.save(bulletin);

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
        Bulletin target = bulletinService.delete(id);
        return target != null;
    }

    @RequestMapping(value = "/update-file", method = RequestMethod.POST)
    public String updateFile(Bulletin bulletin, Model model) {
        fileAttachService.updatePropertyIsNotNull(bulletin.getAttachs().get(0));
        return "redirect:update/" + bulletin.getId();
    }

    @RequestMapping(value = "/delete-file", method = RequestMethod.POST)
    public String deleteFile(Bulletin bulletin, Model model) {
        // 先取主檔資料
        Bulletin b = bulletinService.findOne(bulletin.getId());
        // 取出舊的檔案資料
        FileAttach file = fileAttachService.findOne(bulletin.getAttachs().get(0).getId());
        // 移除主檔內的舊檔案
        b.getAttachs().remove(file);
        // 刪除檔案
        fileAttachService.delete(file);
        // 儲存主檔
        bulletinService.update(b);

        return "redirect:update/" + bulletin.getId();
    }

    @RequestMapping(UrlPattern.EXPORT)
    public void export(@ModelAttribute("queryContext") QueryContext queryContext, HttpServletResponse response) {
        if (null == queryContext) {
            queryContext = new QueryContext();
        }
        AuthorityHelper helper = new AuthorityHelper(SecurityContext.getUser());
        queryContext.getRawConditions().put("ge-depart.left", helper.getDepartmentLeft());
        queryContext.getRawConditions().put("le-depart.left", helper.getDepartmentRight());

        try (InputStream excelTemplate = CountryCodeController.class.getResourceAsStream("/jxls/bulletin.xlsx")) {
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader("Content-Disposition", "attachment;filename=bulletin.xlsx");
            try (OutputStream output = response.getOutputStream()) {
                try (
                    InputStream input = bulletinService.createListReport(queryContext.getConditions(), excelTemplate)) {
                    IOUtils.copy(input, output);
                }
                response.flushBuffer();
            }

        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }

}
