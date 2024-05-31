package com.tist.web.admin;

import javax.annotation.Resource;
import javax.validation.Valid;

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

import com.tist.bean.QueryContext;
import com.tist.constant.UrlPattern;
import com.tist.domain.QuestionnaireMain;
import com.tist.domain.QuestionnaireOption;
import com.tist.domain.QuestionnaireTopic;
import com.tist.service.QuestionnaireMainService;

/**
 * 問卷調查管理
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.QuestionnaireMainController")
@RequestMapping("/admin/questionnaire-main")
public class QuestionnaireMainController {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(QuestionnaireMainController.class);

    private static final String VIEW_INDEX = "/admin/questionnaire-main/questionnaire-main-index";
    private static final String VIEW_INPUT = "/admin/questionnaire-main/questionnaire-main-input";
    private static final String REDIRECT_INDEX = "redirect:index";

    @Resource
    private QuestionnaireMainService questionnaireMainService;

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
        Page<QuestionnaireMain> page = questionnaireMainService.queryAll(context);
        model.addAttribute("page", page);
        return VIEW_INDEX;
    }

    /**
     * 新增畫面
     * 
     * @param model
     * @return
     */
    @GetMapping(UrlPattern.ADD)
    public String add(Model model) {
        QuestionnaireMain main = new QuestionnaireMain();
        QuestionnaireTopic topic = new QuestionnaireTopic();
        topic.getOptions().add(new QuestionnaireOption());
        main.getTopics().add(topic);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /**
     * 儲存
     * 
     * @param main
     *            問卷主檔
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @PostMapping(UrlPattern.SAVE)
    public String save(
        @Valid @ModelAttribute("main") QuestionnaireMain main,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            questionnaireMainService.save(main);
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
        QuestionnaireMain main = questionnaireMainService.findOne(id);
        model.addAttribute("main", main);
        return VIEW_INPUT;
    }

    /**
     * 更新資料
     * 
     * @param main
     *            問卷主檔資料
     * @param bindingResult
     *            資料驗證結果
     * @return
     */
    @PostMapping(UrlPattern.UPDATE)
    public String update(
        @Valid @ModelAttribute("main") QuestionnaireMain main,
        BindingResult bindingResult) {

        String viewName = REDIRECT_INDEX;
        if (bindingResult.hasErrors()) {
            viewName = VIEW_INPUT;
        } else {
            questionnaireMainService.update(main);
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
        QuestionnaireMain target = questionnaireMainService.delete(id);
        return target != null;
    }

}
