package com.tist.bean;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.junit.Assert;
import org.junit.Test;

public class SimpleRuleTest {

    @Test
    public void testCompare() {
        List<SimpleRule> rules = new ArrayList<>();
        rules.add(new SimpleRule("admin", "/admin/index"));
        rules.add(new SimpleRule("admin", "/admin/index"));
        rules.add(new SimpleRule("admin", "/admin/index"));
        rules.add(new SimpleRule("admin", "/admin/index"));

        List<SimpleRule> newRules = rules.stream().distinct().collect(Collectors.toList());

        Assert.assertTrue(newRules.size() == 1);
    }
}
