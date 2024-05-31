package com.tist.web.api;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.SysConfig;
import com.tist.service.SysConfigService;

/**
 * 取得系統代碼
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.ConfigController")
@RequestMapping("/api/config")
public class ConfigController {

    @Resource
    private SysConfigService sysConfigService;

    /**
     * 取得所有代碼檔
     * 
     * @return
     */
    @GetMapping("all")
    public List<SysConfig> findAll() {
        return sysConfigService.findByParentIsNullOrderBySortAsc();
    }
}
