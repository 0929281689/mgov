package com.tist.service.impl;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import com.tist.bean.tree.Node;
import com.tist.domain.Role;
import com.tist.domain.User;
import com.tist.repository.RoleRepository;
import com.tist.security.access.intercept.SecurityMetadataSource;
import com.tist.service.CrudServiceImpl;
import com.tist.service.RoleService;
import com.tist.util.BeanTool;
import com.tist.util.NodeUtils;

/**
 * 角色處理實作
 * 
 * @author Franky
 *
 */
@Transactional
@Service("roleService")
public class RoleServiceImpl extends CrudServiceImpl<Role, String> implements RoleService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "children",
        "accessRules" };

    private RoleRepository repository;

    @Resource
    private SecurityMetadataSource securityMetadataSource;

    @Resource
    public void setRepository(RoleRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public Role fetchAndUpdateBy(Role source) {
        if (null == source) {
            return null;
        }

        if (!BeanTool.isEmpty(source, "parent.id")) {
            source.setParent(repository.findOne(source.getParent().getId()));
        } else {
            source.setParent(null);
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        Role target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public List<Role> findByParentIsNullOrderBySortAsc() {
        return repository.findByParentIsNullOrderBySortAsc();
    }

    @Override
    public Role save(Role source) {
        Role target = super.save(source);
        updateAllLeftAndRight();
        return target;
    }

    @Override
    public Role delete(Role target) {
        super.delete(target);
        updateAllLeftAndRight();
        securityMetadataSource.reloadResource();
        return target;
    }

    @Override
    public Role update(Role source) {
        Role target = super.update(source);
        updateAllLeftAndRight();
        securityMetadataSource.reloadResource();
        return target;
    }

    @Override
    public boolean rename(String id, String name) {
        Assert.notNull(id);
        Assert.notNull(name);
        boolean result = false;
        Role target = repository.findOne(id);
        if (target != null) {
            target.setName(name);
            repository.save(target);
            result = true;
        }
        return result;
    }

    @Override
    public boolean move(String id, String parentId, Integer sort) {
        Assert.notNull(id);
        Role target = findOne(id);
        Role parent = StringUtils.isEmpty(parentId) ? null : findOne(parentId);
        target.setParent(parent);
        target.setSort(sort);

        List<Role> siblings;
        if (null == parent) {
            siblings = repository.findByParentIsNullOrderBySortAsc();
        } else {
            siblings = repository.findByParentIsOrderBySortAsc(parent);
        }
        int position = -1;
        for (Role item : siblings) {
            position++;
            if (position == sort && item != target) {
                position++;
            }
            if (item == target) {
                continue;
            }
            item.setSort(position);
        }
        repository.save(target);
        repository.save(siblings);
        updateAllLeftAndRight();
        return true;
    }

    @Override
    public List<Node> findAllNodes() {
        return repository.findAllNodes();
    }

    @Override
    public List<Node> findAllNodesByUser(User user) {
        List<Object[]> infos = repository.findNodeInfosByUserId(user.getId());
        return infos.stream().map(info -> {
            String id = (String) info[0];
            String parent = info[1] != null ? (String) info[1] : Node.ROOT_ID;
            String text = (String) info[2];
            boolean selected = (boolean) info[3];
            String icon = "user";

            Node node = new Node(id, parent, text, icon);
            node.getState().setSelected(selected);
            return node;
        }).collect(Collectors.toList());
    }

    @Override
    public void updateAllLeftAndRight() {
        final List<Node> nodes = repository.findAllNodes();
        final Map<String, Node> map = nodes
            .stream()
            .collect(Collectors.toMap(Node::getId, Function.identity()));
        NodeUtils.updateLeftAndRight(nodes);

        List<Role> roles = repository.findAll();
        roles.forEach(role -> {
            Node node = map.get(role.getId());
            role.setLeft(node.getLeft());
            role.setRight(node.getRight());
        });
        repository.save(roles);
    }
}
