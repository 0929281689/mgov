package com.tist.service.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.User;
import com.tist.repository.UserRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.DepartmentService;
import com.tist.service.RoleService;
import com.tist.service.UserService;
import com.tist.util.BeanTool;

/**
 * 使用者處理實作
 * 
 * @author Franky
 *
 */
@Transactional
@Service("userService")
public class UserServiceImpl extends CrudServiceImpl<User, String>
    implements UserService {

    private UserRepository repository;

    @Resource
    private DepartmentService departmentService;

    @Resource
    private RoleService roleService;

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "password",
        "passwordConfirm" };

    @Resource
    public void setRepository(UserRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public User fetchAndUpdateBy(User source) {
        if (null == source) {
            return null;
        }

        if (!BeanTool.isEmpty(source, "department.id")) {
            source
                .setDepartment(departmentService.findOne(source.getDepartment().getId()));
        }
        if (source.getRoleIds() != null && !source.getRoleIds().isEmpty()) {
            source.setRoles(
                roleService
                    .findAll(source.getRoleIds())
                    .stream()
                    .collect(Collectors.toSet()));
        } else {
            source.setRoles(
                roleService
                    .fetchAndUpdateBy(
                        source.getRoles().stream().collect(Collectors.toList()))
                    .stream()
                    .collect(Collectors.toSet()));
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        User target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        if (!StringUtils.isEmpty(source.getPassword())
            && StringUtils.equals(source.getPassword(), source.getPasswordConfirm())) {
            target.setPassword(source.getPassword());
        }
        return target;
    }

    @Override
    public Map<String, String> findAllUserName() {
        List<User> users = repository.findAll();
        Map<String, String> map = new LinkedHashMap<>();
        for (User source : users) {
            map.put(source.getId(), source.getName());
        }
        return map;
    }

    @Override
    public User findByUserId(String userId) {
        return repository.findByUserId(userId);
    }

}
