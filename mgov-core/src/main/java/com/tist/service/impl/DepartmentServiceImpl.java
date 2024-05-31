package com.tist.service.impl;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.tist.bean.tree.Node;
import com.tist.config.TistAdminConfig;
import com.tist.domain.Department;
import com.tist.domain.DepartmentType;
import com.tist.domain.FileAttach;
import com.tist.repository.DepartmentRepository;
import com.tist.service.CountryCodeService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.DepartmentService;
import com.tist.service.FileAttachService;
import com.tist.util.BeanTool;
import com.tist.util.NodeUtils;

/**
 * 單位處理實作
 * 
 * @author Franky
 *
 */
@Transactional
@Service("departmentService")
public class DepartmentServiceImpl extends CrudServiceImpl<Department, String>
    implements DepartmentService {

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "createUserId",
        "createTime",
        "photo",
        "communityPoint" };

    @Resource
    private TistAdminConfig config;

    @Resource
    private CountryCodeService countryCodeService;

    @Resource(name = "fileAttachService")
    private FileAttachService fileAttachService;

    private DepartmentRepository repository;

    @Resource
    public void setRepository(DepartmentRepository repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public Department delete(Department target) {
        super.delete(target);
        updateAllLeftAndRight();
        return target;
    }

    @Override
    public Department fetchAndUpdateBy(Department source) {
        if (null == source) {
            return null;
        }

        if (!BeanTool.isEmpty(source, "parent.id")) {
            source.setParent(repository.findOne(source.getParent().getId()));
            updateLevel(source);
        } else {
            source.setParent(null);
        }
        if (!BeanTool.isEmpty(source, "city.id")) {
            source.setCity(countryCodeService.findOne(source.getCity().getId()));
            updateLevel(source);
        } else {
            source.setCity(null);
        }
        if (!BeanTool.isEmpty(source, "town.id")) {
            source.setTown(countryCodeService.findOne(source.getTown().getId()));
            updateLevel(source);
        } else {
            source.setTown(null);
        }
        if (!BeanTool.isEmpty(source, "village.id")) {
            source.setVillage(countryCodeService.findOne(source.getVillage().getId()));
            updateLevel(source);
        } else {
            source.setVillage(null);
        }

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        Department target = repository.findOne(source.getId());
        BeanUtils.copyProperties(source, target, EXCLUDE_PROPERTIES);
        updateLevel(target);
        return target;
    }

    @Override
    public List<Department> findByParentIdOrderBySortAsc(String id) {
        return repository.findByParentIdOrderBySortAsc(id);
    }

    @Override
    public List<Department> findByParentIsNullOrderBySortAsc() {
        return repository.findByParentIsNullOrderBySortAsc();
    }

    @Override
    public List<Department> findByTypesOrderBySortAsc(DepartmentType type) {
        return repository.findByTypesOrderBySortAsc(type);
    }

    @Async
    @Override
    public Department save(Department source) {
        Department target = fetchAndUpdateBy(source);
        if (!BeanTool.isEmpty(source, "photo.file")) {
            FileAttach photo = fileAttachService.save(source.getPhoto().getFile());
            target.setPhoto(photo);
        }
        target = repository.save(target);
        updateAllLeftAndRight();
        return target;
    }

    @Async
    @Override
    public Department update(Department source) {
        Department target = fetchAndUpdateBy(source);
        if (source.getPhoto() != null) {
            target.setPhoto(fileAttachService.update(source.getPhoto()));
        }
        target = repository.save(target);
        updateAllLeftAndRight();
        return target;
    }

    @Override
    public void updateAllLeftAndRight() {
        final List<Node> nodes = repository.findAllNodes();
        final Map<String, Node> map = nodes.stream()
            .collect(Collectors.toMap(Node::getId, Function.identity()));
        NodeUtils.updateLeftAndRight(nodes);

        List<Department> departs = repository.findAll();
        departs.forEach(depart -> {
            Node node = map.get(depart.getId());
            depart.setLeft(node.getLeft());
            depart.setRight(node.getRight());
        });
        repository.save(departs);
    }

    private void updateLevel(Department depart) {
        int level = 0;
        Department parent = depart;
        do {
            if (level >= config.getMaxDepartLevel()) {
                break;
            }
            level++;
            parent = parent.getParent();
        } while (parent != null);
        depart.setLevel(level);
    }

    @Override
    public List<Department> findByLeftBetweenAndTypesInAndNameLike(
        Integer left,
        Integer right,
        Collection<DepartmentType> departmentTypes,
        String name) {
        return repository.findByLeftBetweenAndTypesInAndNameLike(left, right, departmentTypes,
            name);
    }

    @Override
    public List<String> findIdByLeftBetweenAndTypesIn(
        Integer left,
        Integer right,
        Collection<DepartmentType> types) {
        return repository.findIdByLeftBetweenAndTypesIn(left, right, types);
    }

    @Override
    public List<String> findIdByLeftBetweenAndTypesIn(
        Integer left,
        Integer right,
        DepartmentType... types) {
        return findIdByLeftBetweenAndTypesIn(left, right, Arrays.asList(types));
    }
}
