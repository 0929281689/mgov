package com.tist;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@RunWith(SpringJUnit4ClassRunner.class)
@SpringBootTest(classes = MgovPthgApplication.class)
@ActiveProfiles("dev")
public class MgovPthgApplicationTests {

    @Test
    public void contextLoads() {
    }

}
