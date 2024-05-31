package com.tist.web.api;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tist.domain.DaycareAgency;
import com.tist.service.DaycareAgencyService;

/**
 * 托育養護機構
 * 
 * @author Franky
 */
@RestController("com.tist.web.api.DaycareAgencyController")
@RequestMapping("/api/daycare-agency")
public class DaycareAgencyController {

    @Resource
    private DaycareAgencyService daycareAgencyService;

    @GetMapping("all")
    public List<DaycareAgency> findAll() {

        return daycareAgencyService.findAll();
    }
}
