package com.tist.util;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.Assert;
import org.junit.Test;

public class DateUtilsTest {

    @Test
    public void testFormatter() {
        LocalDateTime now = LocalDateTime.now();
        System.err.println(DateUtils.format(now, DateUtils.EEEMMDD_SAY));
    }

    @Test
    public void testGetSystemMingquoYear() {
        LocalDate now = LocalDate.now();
        String year = DateUtils.format(now, DateUtils.EEE);
        Assert.assertTrue(year.length() == 3);
        System.err.println(year);
    }
}
