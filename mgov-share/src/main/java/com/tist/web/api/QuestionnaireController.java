package com.tist.web.api;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.QuestionnaireMain;
import com.tist.service.QuestionnaireMainService;

/**
 * 取得問卷調查
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.QuestionnaireController")
@RequestMapping("/api/questionnaire")
public class QuestionnaireController {

    @Resource
    private QuestionnaireMainService questionnaireMainService;

    /**
     * 取得所有代碼檔
     * 
     * @return
     */
    @GetMapping("all")
    public List<QuestionnaireMain> findAll() {
        return questionnaireMainService.findActives();
    }
}
