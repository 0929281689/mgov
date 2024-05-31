package com.tist.web.api;

import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.validation.Valid;

import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.bean.api.AppResult;
import com.tist.domain.AppDm;
import com.tist.domain.AppDmNotice;
import com.tist.service.AppDmNoticeService;
import com.tist.service.AppDmService;

/**
 * 身障證明換證
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.AppDmController")
@RequestMapping("/api/app-dm")
public class AppDmController extends AbstractAppController<AppDmService, AppDm> {

    @Resource
    private AppDmService appDmService;

    @Resource
    private AppDmNoticeService appDmNoticeService;

    @PostConstruct
    public void init() {
        setService(appDmService);
    }

    /**
     * 取得被指派的身障換證
     * 
     * @param userId
     * @return
     */
    @GetMapping("query/{userId}")
    public List<AppDm> queryByUserId(@PathVariable("userId") String userId) {
        return appDmService.findAssignsByFirstOfficerId(userId);
    }

    /**
     * 更新紀錄
     * 
     * @param main
     * @param bindingResult
     * @return
     */
    @PostMapping("update")
    public AppResult update(
        @Valid @ModelAttribute("main") AppDm main,
        BindingResult bindingResult) {
        AppResult result = save(main, bindingResult);
        AppDm target = appDmService.findOne(main.getId());
        if (target != null && target.getNotice() != null) {
            AppDmNotice notice = target.getNotice();
            notice.setCompleted(true);
            appDmNoticeService.update(notice);
        }
        return result;
    }
}
