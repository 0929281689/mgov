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
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tist.bean.SimpleRequestMap;
import com.tist.bean.tree.Node;
import com.tist.constant.UrlPattern;
import com.tist.domain.Program;
import com.tist.service.LocaleMessageService;
import com.tist.service.ProgramService;
import com.tist.util.JsonUtils;

/**
 * 選單管理
 * 
 * @author Franky
 */
@Controller("adminProgramController")
@RequestMapping("/admin/program")
public class ProgramController {

    private static final Logger LOGGER = LoggerFactory.getLogger(ProgramController.class);
    private static final String VIEW_INDEX = "/admin/program/program-index";

    @Resource
    private ProgramService programService;

    @Resource
    private LocaleMessageService localeMessageService;

    @Resource
    private RequestMappingHandlerMapping mappingHandler;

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
        List<Node> nodes = programService.findAllNodes();
        List<SimpleRequestMap> requestMaps = programService.getRequestMappings(mappingHandler);
        String requestMapsJson = "[]";
        String programsJson = "[]";
        try {
            programsJson = JsonUtils.stringify(nodes);
            requestMapsJson = JsonUtils.stringify(requestMaps);
        } catch (JsonProcessingException e) {
            LOGGER.warn(e.getLocalizedMessage());
        }
        model.addAttribute("programsJson", programsJson);
        model.addAttribute("requestMapsJson", requestMapsJson);
        return VIEW_INDEX;
    }

    /**
     * 儲存選單
     * 
     * @param program
     *            選單
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = UrlPattern.SAVE, method = RequestMethod.POST)
    @ResponseBody
    public Program save(
        @Valid @ModelAttribute("program") Program program,
        BindingResult bindingResult) {
        Program target = program;
        if (!bindingResult.hasErrors()) {
            target = programService.save(program);
        }
        return target;
    }

    /**
     * 取得單筆選單資料
     * 
     * @param id
     *            選單識別碼
     * @return
     */
    @RequestMapping(value = UrlPattern.GET, method = RequestMethod.GET)
    @ResponseBody
    public Program get(@PathVariable("id") String id) {
        return programService.findOne(id);
    }

    /**
     * 更新選單資料
     * 
     * @param program
     *            選單
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @RequestMapping(value = UrlPattern.UPDATE, method = RequestMethod.POST)
    @ResponseBody
    public Program update(
        @Valid @ModelAttribute("program") Program program,
        BindingResult bindingResult) {
        if (!bindingResult.hasErrors()) {
            programService.update(program);
        }
        return program;
    }

    /**
     * 資料刪除
     * 
     * @param id
     * @return
     */
    @RequestMapping(value = UrlPattern.DELETE, method = RequestMethod.GET)
    @ResponseBody
    public boolean delete(@PathVariable("id") String id) {
        Program target = programService.delete(id);
        return target != null;
    }

    /**
     * 變更選單名稱
     * 
     * @param id
     *            選單識別碼
     * @param name
     *            新名稱
     * @return
     */
    @RequestMapping(value = UrlPattern.RENAME, method = RequestMethod.POST)
    @ResponseBody
    public boolean rename(@RequestParam("id") String id, @RequestParam("name") String name) {
        return programService.rename(id, name);
    }

    /**
     * 移動選單位置
     * 
     * @param id
     *            選單識別碼
     * @param parentId
     *            上層選單識別碼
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

        return programService.move(id, parentId, sort);
    }

}
