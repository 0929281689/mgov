package com.tist.web.api;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.AppHelp;
import com.tist.domain.AppType;
import com.tist.service.AppHelpService;

@RestController("com.tist.web.api.AppHelpController")
@RequestMapping("/api/app-help")
public class AppHelpController extends AbstractAppController<AppHelpService, AppHelp> {

    @Resource
    private AppHelpService appHelpService;

    @PostConstruct
    public void init() {
        setService(appHelpService);
    }

    /**
     * 透過申請人身分證字號取得所有案件的資訊
     * 
     * @param id
     *            身分證字號
     * @return
     */
    @GetMapping("find/{id}")
    public List<AppHelp> queryById(@PathVariable("id") String id) {
        return appHelpService.findByPersonId(id);
    }

    @GetMapping("find/{appType}/{id}")
    public List<AppHelp> queryByAppTypeAndId(
        @PathVariable("appType") String appType,
        @PathVariable("id") String id) {

        // * 沒辦法直接利用 AppType.code 或 AppType.name 來進行 JPA 查詢(冏rz..
        AppType type = null;
        for (AppType item : AppType.values()) {
            if (StringUtils.equals(item.getCode(), appType)) {
                type = item;
                break;
            }
        }

        List<AppHelp> list = Collections.emptyList();
        if (!Objects.isNull(type))
            list = appHelpService.findByAppTypeAndPersonId(type, id);

        return list;
    }
}
