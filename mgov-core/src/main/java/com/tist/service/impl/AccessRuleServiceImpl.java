package com.tist.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang.StringUtils;
import org.springframework.stereotype.Service;

import com.tist.bean.SimpleRule;
import com.tist.domain.AccessRule;
import com.tist.domain.Program;
import com.tist.domain.Role;
import com.tist.repository.AccessRuleRepository;
import com.tist.repository.ProgramRepository;
import com.tist.repository.RoleRepository;
import com.tist.security.access.intercept.SecurityMetadataSource;
import com.tist.service.AccessRuleService;
import com.tist.service.CrudServiceImpl;

/**
 * 存取權限處理實作
 * 
 * @author Franky
 *
 */
@Transactional
@Service("accessRuleService")
public class AccessRuleServiceImpl extends CrudServiceImpl<AccessRule, String>
    implements AccessRuleService {

    private AccessRuleRepository repository;

    @Resource
    private RoleRepository roleRepository;

    @Resource
    private ProgramRepository programRepository;

    @Resource
    private SecurityMetadataSource securityMetadataSource;

    @Resource
    public void setRepository(AccessRuleRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public AccessRule fetchAndUpdateBy(AccessRule source) {
        return source;
    }

    @Override
    public void updateByRoleIdAndProgramActions(String roleId, List<String> programActions) {
        Role role = roleRepository.getOne(roleId);
        role.getAccessRules().clear();

        List<String> actions = (null != programActions) ? programActions : new ArrayList<>();
        Map<String, Boolean> map = actions
            .stream()
            .collect(Collectors.toMap(String::toString, action -> Boolean.TRUE));

        List<Program> programs = programRepository.findAll();

        List<AccessRule> rules = programs
            .stream()
            .map(program -> {
                AccessRule rule = new AccessRule();
                rule.setRole(role);
                rule.setProgram(program);
                for (String action : program.getActions()) {
                    String key = program.getId() + "_" + action;
                    rule.getActions().put(action, map.containsKey(key));
                }

                return rule;
            })
            .filter(
                rule -> !rule.getActions().isEmpty() || map.containsKey(rule.getProgram().getId()))
            .collect(Collectors.toList());

        role.getAccessRules().addAll(rules);
        roleRepository.save(role);

        securityMetadataSource.reloadResource();
    }

    @Override
    public Map<String, Boolean> findProgramActionsByRole(Role role) {
        List<AccessRule> rules = role.getAccessRules();
        Map<String, Boolean> map = new ConcurrentHashMap<>();
        rules.forEach(rule -> {
            if (rule.getActions().isEmpty()) {
                map.put(rule.getProgram().getId(), Boolean.TRUE);
            } else {
                rule.getActions().forEach((k, v) -> {
                    String key = rule.getProgram().getId() + "_" + k;
                    map.put(key, v);
                });
            }
        });
        return map;
    }

    @Override
    public List<SimpleRule> findAllSimpleRules() {
        Pattern indexPattern = Pattern.compile("(\\/admin\\/[\\w\\-]+)\\/index");
        List<SimpleRule> rules = repository.findAllSimpleRules();
        List<SimpleRule> extraRules = new ArrayList<>();
        rules.forEach(rule -> {
            extraRules.add(new SimpleRule(rule.getRole(), rule.getUrlPattern() + "(\\..*)?"));

            Matcher matcher = indexPattern.matcher(rule.getUrlPattern());
            if (matcher.find()) {
                extraRules.add(
                    new SimpleRule(rule.getRole(),
                        StringUtils.left(rule.getUrlPattern(), rule.getUrlPattern().length() - 6)
                            + "(\\/|[\\?\\.]{1}.*)?"));
            }
        });
        rules.addAll(extraRules);

        return rules.stream().distinct().collect(Collectors.toList());
    }

}
