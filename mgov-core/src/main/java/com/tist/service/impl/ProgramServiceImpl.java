package com.tist.service.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.inject.Inject;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import com.tist.bean.SimpleRequestMap;
import com.tist.bean.menu.Menu;
import com.tist.bean.menu.MenuItem;
import com.tist.bean.tree.Node;
import com.tist.domain.AccessRule;
import com.tist.domain.Program;
import com.tist.domain.Role;
import com.tist.domain.User;
import com.tist.repository.AccessRuleRepository;
import com.tist.repository.ProgramRepository;
import com.tist.repository.RoleRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.ProgramService;
import com.tist.util.BeanTool;

/**
 * 選單處理實作
 * 
 * @author Franky
 *
 */
@Transactional
@Component("programService")
public class ProgramServiceImpl extends CrudServiceImpl<Program, String>
    implements ProgramService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "children" };

    private ProgramRepository repository;

    @Inject
    private AccessRuleRepository ruleRepository;

    @Inject
    private RoleRepository roleRepository;

    @Resource
    public void setRepository(ProgramRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public Program delete(Program target) {
        List<AccessRule> rules = ruleRepository.findAll("program", target);
        List<Role> roles = rules.stream().map(rule -> rule.getRole()).distinct()
            .collect(Collectors.toList());

        if (!roles.isEmpty()) {
            roles.forEach(role -> {
                role.getAccessRules().removeAll(rules);
            });
            roleRepository.save(roles);
        }
        return super.delete(target);
    }

    @Override
    public Program fetchAndUpdateBy(Program source) {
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

        Program target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        return target;
    }

    @Override
    public List<Program> findByParentIsNullOrderBySortAsc() {
        return repository.findByParentIsNullOrderBySortAsc();
    }

    @Override
    public boolean rename(String id, String name) {
        Assert.notNull(id);
        Assert.notNull(name);
        boolean result = false;
        Program target = repository.findOne(id);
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
        Program target = findOne(id);
        Program parent = StringUtils.isEmpty(parentId) ? null : findOne(parentId);
        target.setParent(parent);
        target.setSort(sort);

        List<Program> siblings;
        if (null == parent) {
            siblings = repository.findByParentIsNullOrderBySortAsc();
        } else {
            siblings = repository.findByParentIsOrderBySortAsc(parent);
        }
        int position = -1;
        for (Program item : siblings) {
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

        return true;
    }

    @Override
    public List<SimpleRequestMap> getRequestMappings(
        RequestMappingHandlerMapping handler) {

        Pattern adminPattern = Pattern.compile("(\\/admin\\/[\\w\\-]+)\\/([\\w\\-]+)");
        Map<RequestMappingInfo, HandlerMethod> methods = handler.getHandlerMethods();
        Map<String, SimpleRequestMap> map = new HashMap<>();

        for (Entry<RequestMappingInfo, HandlerMethod> entry : methods.entrySet()) {
            RequestMappingInfo key = entry.getKey();
            HandlerMethod value = entry.getValue();
            Class<?> controller = value.getBeanType();
            Class<?> returnType = value.getMethod().getReturnType();
            if (returnType != String.class) {
                continue;
            }

            Set<String> patterns = key.getPatternsCondition().getPatterns();
            for (String pattern : patterns) {
                Matcher matcher = adminPattern.matcher(pattern);
                if (matcher.find()) {
                    if (!value.getMethod().isAnnotationPresent(ResponseBody.class)) {
                        String base = matcher.group(1);
                        String action = matcher.group(2);
                        SimpleRequestMap srm;
                        if (!map.containsKey(controller.getName())) {
                            srm = new SimpleRequestMap();
                            srm.setController(controller.getName());
                            srm.setBase(base);
                            srm.add(action);
                            map.put(controller.getName(), srm);
                        } else {
                            srm = map.get(controller.getName());
                            srm.add(action);
                        }
                    }

                }
            }

        }

        return new ArrayList<>(map.values());
    }

    @Override
    public List<Node> findAllNodes() {
        return repository.findAllNodes();
    }

    @Override
    public List<Node> findRoleAllNodes(Role role) {
        List<Node> nodes = new ArrayList<>();
        List<Object[]> infos = repository.findNodeInfosByRole(role.getId());
        String preProgramId = "";

        // 修正選單只選部份功能時，上層選單不能選取，但是資料庫必須紀錄已選取(當初沒規劃那麼細的狀態)
        Map<String, Boolean> parentSelecteds = new HashMap<>();
        for (Object[] data : infos) {
            String programId = (String) data[0];
            String programParent = (null != data[1]) ? (String) data[1] : null;
            boolean selected = (boolean) data[5];
            if (!StringUtils.isEmpty(programId)
                && !StringUtils.isEmpty(programParent)
                && false == selected) {
                parentSelecteds.put(programParent, false);
            }
        }
        for (Object[] data : infos) {
            String programId = (String) data[0];
            String programParent = (null != data[1]) ? (String) data[1] : null;
            String name = (String) data[2];
            String icon = (String) data[3];
            String action = (null != data[4]) ? (String) data[4] : null;
            String id = action != null ? programId + "_" + action : programId;
            String parent = action != null ? programId : programParent;
            String text = action != null ? action : name;

            boolean selected = parentSelecteds.containsKey(programId)
                ? parentSelecteds.get(programId) : (boolean) data[5];

            if (!StringUtils.equals(preProgramId, programId)
                && !StringUtils.isEmpty(action)) {
                Node pNode = new Node(programId, programParent, name, icon);
                nodes.add(pNode);
            }

            if (action != null) {
                icon = "flag";
            }

            Node node = new Node(id, parent, text, icon);
            node.getState().setSelected(selected);
            nodes.add(node);

            preProgramId = programId;
        }

        return nodes;
    }

    @Cacheable(cacheNames = "menus", key = "#user.id", sync = true)
    @Override
    public List<Menu> findMenus(User user) {
        List<Object[]> infos = repository.findMenusByUserId(user.getId());
        Map<String, Menu> map = new LinkedHashMap<>();

        Menu menu;
        MenuItem item;
        for (Object[] info : infos) {
            String id = (null != info[0]) ? (String) info[0] : null;
            String parent = (null != info[1]) ? (String) info[1] : null;
            String name = (null != info[2]) ? (String) info[2] : null;
            String icon = (null != info[3]) ? (String) info[3] : null;
            String url = (null != info[4]) ? (String) info[4] : null;

            if (StringUtils.isEmpty(parent)) {
                menu = new Menu();
                menu.setIcon(icon);
                menu.setLabel(name);
                menu.setUrl(url);
                map.put(id, menu);
            }
        }
        for (Object[] info : infos) {
            String parent = (null != info[1]) ? (String) info[1] : null;
            String name = (null != info[2]) ? (String) info[2] : null;
            String icon = (null != info[3]) ? (String) info[3] : null;
            String url = (null != info[4]) ? (String) info[4] : null;

            if (!StringUtils.isEmpty(parent)) {
                menu = map.get(parent);
                if (null == menu) {
                    continue;
                }
                item = new MenuItem();
                item.setIcon(icon);
                item.setLabel(name);
                item.setUrl(url);
                menu.getChildren().add(item);

            }
        }

        return map.values().stream().collect(Collectors.toList());
    }

    @Override
    public List<Menu> findMenus(User user, String currentUrl) {
        Pattern adminPattern = Pattern.compile("(\\/admin\\/[\\w\\-]+)(\\/([\\w\\-]+))?");
        String baseUrl = "";

        Matcher matcher = adminPattern.matcher(currentUrl);
        if (matcher.find()) {
            baseUrl = matcher.group(1);
        }

        List<Menu> menus = findMenus(user);
        for (Menu menu : menus) {
            menu.setSelected(StringUtils.equals(baseUrl, menu.getUrl()));
            for (MenuItem item : menu.getChildren()) {
                item.setSelected(StringUtils.equals(baseUrl, item.getUrl()));
                if (item.isSelected()) {
                    menu.setSelected(true);
                }
            }
        }

        return menus;
    }

    @Override
    public List<String> findActiveUrlPatterns() {
        Pattern indexPattern = Pattern.compile("(\\/admin\\/[\\w\\-]+)\\/index");
        List<String> patterns = repository.findActiveUrlPatterns();

        return patterns.stream().flatMap(pattern -> {
            List<String> newPatterns = new ArrayList<>();
            newPatterns.add(pattern + "(\\..*)?");
            Matcher matcher = indexPattern.matcher(pattern);
            if (matcher.find()) {
                newPatterns.add(StringUtils.left(pattern, pattern.length() - 6)
                    + "(\\/|[\\?\\.]{1}.*)?");
            }
            return newPatterns.stream();
        }).distinct().sorted().collect(Collectors.toList());
    }

}
