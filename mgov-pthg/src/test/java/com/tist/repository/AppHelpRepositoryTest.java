package com.tist.repository;

import java.util.List;

import javax.annotation.Resource;

import org.apache.commons.lang3.StringUtils;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import com.tist.MgovPthgApplication;
import com.tist.domain.AppHelp;
import com.tist.domain.AppType;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = MgovPthgApplication.class)
@ActiveProfiles("test")
public class AppHelpRepositoryTest {

    @Resource
    private AppHelpRepository repository;

    @Test
    public void testFindByAppPersonPersonId() {
        List<AppHelp> list = repository.findByAppPersonPersonId("V223456789");
        System.err.println(list.size());
    }

    @Test
    public void testFindByAppTypeAndAppPersonPersonId() {
        AppType type = null;
        for (AppType item : AppType.values()) {
            if (StringUtils.equals(item.getCode(), "H1")) {
                type = item;
                break;
            }
        }

        List<AppHelp> list = repository.findByAppTypeAndAppPersonPersonId(type, "V223456789");
        System.err.println(list.size());
    }
}
