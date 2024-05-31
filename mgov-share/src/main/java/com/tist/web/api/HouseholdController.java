package com.tist.web.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 戶政資料管理
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.HouseholdController")
@RequestMapping("/api/household")
public class HouseholdController {

    // TODO: 還不知道戶政的格式
    @GetMapping("find/{id}")
    public Object findOneById(@PathVariable("id") String id) {
        return null;
    }
}
