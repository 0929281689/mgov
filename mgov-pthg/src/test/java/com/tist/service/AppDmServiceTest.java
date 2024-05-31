package com.tist.service;

import java.util.List;

import javax.annotation.Resource;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.tist.MgovPthgApplication;
import com.tist.domain.AppDm;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = MgovPthgApplication.class)
@ActiveProfiles("test")
public class AppDmServiceTest {

    @Resource
    private AppDmService appDmService;

    @Test
    public void testFindAssignsByFirstOfficerId() {
        List<AppDm> appDms = appDmService
            .findAssignsByFirstOfficerId("4028810657d274920157d584eea901c4");
        System.err.println(appDms.size());
    }
}
