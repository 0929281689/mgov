package com.tist.web.api;

import java.util.ArrayList;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.bean.QueryContext;
import com.tist.domain.PrivacyQueryLog;
import com.tist.domain.PrivacyType;
import com.tist.domain.WelfareRecord;
import com.tist.security.SecurityContext;
import com.tist.service.PrivacyQueryLogService;
import com.tist.service.SysConfigService;
import com.tist.service.WelfareRecordService;

/**
 * 已領福利
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.WelfareRecordController")
@RequestMapping("/api/welfare-record")
public class WelfareRecordController {

    @Resource
    private WelfareRecordService welfareRecordService;

    @Resource
    private PrivacyQueryLogService privacyQueryLogService;

    @Resource
    private SysConfigService sysConfigService;

    @PostMapping("query")
    public List<WelfareRecord> query(
        @ModelAttribute("queryContext") QueryContext queryContext,
        HttpServletRequest request) {

        List<WelfareRecord> items = new ArrayList<>();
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
                items = welfareRecordService.findAll("appPerson.personId", personId);
            }
        }
        return items;
    }
}
