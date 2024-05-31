package com.tist.web.admin;

import java.util.List;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.tist.annotation.SysConfigResource;
import com.tist.bean.QueryContext;
import com.tist.constant.MainConfig;
import com.tist.constant.UrlPattern;
import com.tist.domain.PrivacyQueryLog;
import com.tist.domain.PrivacyType;
import com.tist.domain.WelfareRecord;
import com.tist.security.SecurityContext;
import com.tist.service.PrivacyQueryLogService;
import com.tist.service.SysConfigService;
import com.tist.service.WelfareRecordService;

/**
 * 已領福利查詢
 * 
 * @author Franky
 */
@Controller("com.tist.web.admin.WelfareRecordController")
@RequestMapping("/admin/welfare-record")
public class WelfareRecordController {

    private static final String VIEW_INDEX = "/admin/welfare-record/welfare-record-index";
    private static final String VIEW_INPUT = "/admin/welfare-record/welfare-record-input";

    @Resource
    private WelfareRecordService welfareRecordService;

    @Resource
    private PrivacyQueryLogService privacyQueryLogService;

    @Resource
    private SysConfigService sysConfigService;

    @SysConfigResource(MainConfig.WELFARE_QUERY_REASON)
    private Map<String, String> reasons;

    @ModelAttribute(name = "reasons")
    public Map<String, String> getReasons() {
        return reasons;
    }

    @RequestMapping({ UrlPattern.EMPTY, UrlPattern.INDEX })
    public String index(
        @ModelAttribute("queryContext") QueryContext queryContext,
        Model model,
        HttpServletRequest request) {
        if (queryContext != null) {
            String personId = queryContext.getConditions().get("personId");
            String reasonId = queryContext.getConditions().get("reasonId");
            String memo = queryContext.getConditions().get("memo");
            if (!StringUtils.isEmpty(personId) && !StringUtils.isEmpty(reasonId)) {
                PrivacyQueryLog log = new PrivacyQueryLog();
                log.setAsker(SecurityContext.getUser());
                log.setSearch(personId);
                log.setReason(sysConfigService.findOne(reasonId));
                log.setNote(memo);
                log.setType(PrivacyType.已領福利);
                log.setRemoteIp(request.getRemoteAddr());

                privacyQueryLogService.save(log);
                List<WelfareRecord> items = welfareRecordService
                    .findAll("appPerson.personId", personId);
                model.addAttribute("items", items);
            }
        }

        return VIEW_INDEX;
    }

    @GetMapping(UrlPattern.EDIT)
    public String edit(@PathVariable("id") String id, Model model) {
        model.addAttribute("welfareRecord", welfareRecordService.findOne(id));
        return VIEW_INPUT;
    }
}
