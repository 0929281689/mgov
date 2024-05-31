package com.tist.web.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 身障資格管理
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.DmController")
@RequestMapping("/api/dm")
public class DmController {

    // TODO: 還不知道身障資格的格式
    @GetMapping("find/{id}")
    public Object findOneById(@PathVariable("id") String id) {
        return null;
    }
}
