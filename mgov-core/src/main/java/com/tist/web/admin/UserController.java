package com.tist.web.admin;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tist.bean.QueryContext;
import com.tist.bean.tree.Node;
import com.tist.constant.UrlPattern;
import com.tist.domain.Department;
import com.tist.domain.User;
import com.tist.service.LocaleMessageService;
import com.tist.service.RoleService;
import com.tist.service.UserService;
import com.tist.util.JsonUtils;

/**
 * 使用者資料管理
 * 
 * @author Franky
 *
 */
@Controller("adminUserController")
@RequestMapping("/admin/user")
public class UserController {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserController.class);

    private static final String VIEW_INDEX = "/admin/user/user-index";
    private static final String VIEW_INPUT = "/admin/user/user-input";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource(name = "userService")
    private UserService userService;

    @Resource
    private RoleService roleService;

    @Resource
    private LocaleMessageService localeMessageService;

    /** 停用選項 */
    private Map<String, String> disables = null;

    @ModelAttribute("disables")
    public Map<String, String> getDisables() {
        if (null == disables) {
            disables = new LinkedHashMap<>();
            disables
                .put("true", localeMessageService.getMessage("department.disable.yes"));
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
    public String index(
        @ModelAttribute("queryContext") QueryContext queryContext,
        Model model) {

        QueryContext context = (null != queryContext) ? queryContext : new QueryContext();
        context.getConditions().put("class", User.class.getName());
        Page<User> page = userService.queryAll(context);
        model.addAttribute("page", page);

        return VIEW_INDEX;
    }

    /**
     * 取得單位的代碼與上層的代碼
     * 
     * @param depart
     *            要查詢的單位
     * @return
     */
    private List<String> getDepartIds(Department depart) {
        List<String> ids = new ArrayList<>();
        if (depart != null) {
            ids.add(depart.getId());
            if (depart.getParent() != null) {
                ids.addAll(getDepartIds(depart.getParent()));
            }
        }
        return ids;
    }

    /**
     * 編輯畫面
     * 
     * @param id
     *            主檔的代碼
     * @param model
     * @return
     */
    @RequestMapping(value = UrlPattern.EDIT, method = RequestMethod.GET)
    public String edit(@PathVariable("id") String id, Model model) {
        User user = userService.findOne(id);
        List<String> departIds = getDepartIds(user.getDepartment());
        Collections.reverse(departIds);
        String rolesJson = "[]";
        List<Node> roles = roleService.findAllNodesByUser(user);
        try {
            rolesJson = JsonUtils.stringify(roles);
        } catch (JsonProcessingException e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
        model.addAttribute("user", user);
        model.addAttribute("departIds", departIds);
        model.addAttribute("rolesJson", rolesJson);
        return VIEW_INPUT;
    }

    /**
     * 更新資料
     * 
     * @param user
     *            使用者資料
     * @param result
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    public String update(@Valid @ModelAttribute("user") User user, BindingResult result) {
        List<String> roleIds = user
            .getRoles()
            .stream()
            .map(role -> role.getId())
            .collect(Collectors.toList());
        user.getRoles().addAll(roleService.findAll(roleIds));
        String viewName = REDIRECT_INDEX;
        if (result.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            userService.update(user);
        }
        return viewName;
    }

    /**
     * 新增畫面
     * 
     * @param model
     * @return
     */
    @RequestMapping(value = UrlPattern.ADD, method = RequestMethod.GET)
    public String add(Model model) {
        User user = new User();
        String rolesJson = "[]";
        List<Node> roles = roleService.findAllNodes();
        try {
            rolesJson = JsonUtils.stringify(roles);
        } catch (JsonProcessingException e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
        model.addAttribute("user", user);
        model.addAttribute("rolesJson", rolesJson);
        return VIEW_INPUT;
    }

    /**
     * 儲存
     * 
     * @param user
     *            使用者資料
     * @param result
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = "/add", method = RequestMethod.POST)
    public String save(@Valid @ModelAttribute("user") User user, BindingResult result) {
        String viewName = REDIRECT_INDEX;
        List<String> roleIds = user
            .getRoles()
            .stream()
            .map(role -> role.getId())
            .collect(Collectors.toList());
        user.getRoles().addAll(roleService.findAll(roleIds));
        if (result.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            userService.save(user);
        }
        return viewName;
    }

    /**
     * 刪除資料
     * 
     * @param id
     * @return
     */
    @RequestMapping(value = UrlPattern.DELETE, method = RequestMethod.GET)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        User target = userService.delete(id);
        return target != null;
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
        context.getConditions().put("class", User.class.getName());

        try (InputStream excelTemplate = UserController.class
            .getResourceAsStream("/jxls/user.xlsx")) {
            // 回傳到前端
            response.setContentType("application/octet-stream");
            // 檔案命名
            response.setHeader("Content-Disposition", "attachment;filename=user.xlsx");
            try (OutputStream output = response.getOutputStream();
                InputStream input = userService
                    .createListReport(context.getConditions(), excelTemplate)) {
                IOUtils.copy(input, output);
                response.flushBuffer();
            }

        } catch (Exception e) {
            LOGGER.error(e.getLocalizedMessage(), e);
        }
    }
}
