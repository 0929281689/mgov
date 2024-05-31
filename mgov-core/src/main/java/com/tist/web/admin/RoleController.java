package com.tist.web.admin;

import java.util.List;

import javax.annotation.Resource;
import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tist.bean.tree.Node;
import com.tist.constant.UrlPattern;
import com.tist.domain.Role;
import com.tist.service.AccessRuleService;
import com.tist.service.LocaleMessageService;
import com.tist.service.ProgramService;
import com.tist.service.RoleService;
import com.tist.util.JsonUtils;

/**
 * 角色管理
 * 
 * @author Franky
 */
@Controller("adminRoleController")
@RequestMapping("/admin/role")
public class RoleController {

    private static final Logger LOGGER = LoggerFactory.getLogger(RoleController.class);
    private static final String VIEW_INDEX = "/admin/role/role-index";
    private static final String VIEW_RULE = "/admin/role/role-rule";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource
    private LocaleMessageService localeMessageService;

    @Resource
    private RoleService roleService;

    @Resource
    private ProgramService programService;

    @Resource
    private AccessRuleService accessRuleService;

    /**
     * 預設畫面
     * 
     * @param queryContext
     *            查詢相關設定
     * @param model
     * @return
     */
    @RequestMapping(value = { UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(Model model) {
        List<Node> nodes = roleService.findAllNodes();
        String rolesJson = "[]";
        try {
            rolesJson = JsonUtils.stringify(nodes);
        } catch (JsonProcessingException e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
        model.addAttribute("rolesJson", rolesJson);
        return VIEW_INDEX;
    }

    /**
     * 儲存
     * 
     * @param role
     *            角色
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    @ResponseBody
    public Role save(@Valid @ModelAttribute("role") Role role, BindingResult bindingResult) {
        Role target = role;
        if (!bindingResult.hasErrors()) {
            target = roleService.save(role);
        }
        return target;
    }

    /**
     * 取得單筆紀錄
     * 
     * @param id
     *            主檔代碼
     * @return
     */
    @RequestMapping(value = UrlPattern.GET, method = RequestMethod.GET)
    @ResponseBody
    public Role get(@PathVariable("id") String id) {
        return roleService.findOne(id);
    }

    /**
     * 更新資料
     * 
     * @param role
     *            角色
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    @ResponseBody
    public Role update(@Valid @ModelAttribute("role") Role role, BindingResult bindingResult) {
        if (!bindingResult.hasErrors()) {
            roleService.update(role);
        }
        return role;
    }

    /**
     * 刪除
     * 
     * @param id
     *            主檔代碼
     * @return
     */
    @RequestMapping(value = UrlPattern.DELETE, method = RequestMethod.GET)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        Role target = roleService.delete(id);
        return target != null;
    }

    /**
     * 更名
     * 
     * @param id
     *            主檔代碼
     * @param name
     *            新名稱
     * @return
     */
    @RequestMapping(value = UrlPattern.RENAME, method = RequestMethod.POST)
    @ResponseBody
    public boolean rename(@RequestParam("id") String id, @RequestParam("name") String name) {
        return roleService.rename(id, name);
    }

    /**
     * 移動位置
     * 
     * @param id
     *            主檔識別碼
     * @param parentId
     *            主檔上層角色識別碼
     * @param sort
     *            排序
     * @return
     */
    @RequestMapping(value = UrlPattern.MOVE, method = RequestMethod.POST)
    @ResponseBody
    public boolean move(
        @RequestParam("id") String id,
        @RequestParam("parentId") String parentId,
        @RequestParam("sort") Integer sort) {

        return roleService.move(id, parentId, sort);
    }

    /**
     * 顯示存取規則
     * 
     * @param id
     * @param model
     * @return
     */
    @RequestMapping(value = UrlPattern.SHOW_RULE, method = RequestMethod.GET)
    public String showRule(@PathVariable("id") String id, Model model) {
        Role role = roleService.findOne(id);
        List<Node> rules = programService.findRoleAllNodes(role);
        String rulesJson = "[]";
        try {
            rulesJson = JsonUtils.stringify(rules);
        } catch (JsonProcessingException e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
        model.addAttribute("role", role);
        model.addAttribute("rulesJson", rulesJson);
        return VIEW_RULE;
    }

    /**
     * 儲存存取規則
     * 
     * @param id
     * @param programActions
     * @return
     */
    @RequestMapping(value = UrlPattern.RULE, method = RequestMethod.POST)
    public String saveRule(
        @RequestParam("id") String id,
        @RequestParam(value = "programActions", required = false) List<String> programActions) {
        accessRuleService.updateByRoleIdAndProgramActions(id, programActions);
        return REDIRECT_INDEX;
    }

}
