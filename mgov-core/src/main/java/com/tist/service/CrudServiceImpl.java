package com.tist.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import javax.persistence.Tuple;

import org.apache.commons.beanutils.PropertyUtils;
import org.jxls.common.Context;
import org.jxls.util.JxlsHelper;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;

import com.tist.bean.QueryContext;
import com.tist.repository.BaseRepository;
import com.tist.util.BeanTool;

/**
 * 實作CrudService
 * 
 * @author Franky
 *
 * @param <T>
 * @param <ID>
 */
public abstract class CrudServiceImpl<T, ID extends Serializable>
    implements CrudService<T, ID> {

    private BaseRepository<T, ID> repository;

    @Override
    public void setRepository(BaseRepository<T, ID> repository) {
        this.repository = repository;
    }

    @Override
    public List<T> fetchAndUpdateBy(List<T> sources) {
        List<T> actives = new ArrayList<>();
        if (null == sources) {
            return actives;
        }
        for (T source : sources) {
            T target = fetchAndUpdateBy(source);
            if (null != target) {
                actives.add(target);
            }
        }
        return actives;
    }

    @Override
    public T save(T source) {
        T target = fetchAndUpdateBy(source);
        return repository.save(target);
    }

    @Override
    public T delete(T target) {
        repository.delete(target);
        return target;
    }

    @Override
    public T delete(ID id) {
        T target = repository.findOne(id);
        return delete(target);
    }

    @Override
    public T findOne(ID id) {
        return repository.findOne(id);
    }

    @Override
    public T findOne(String propertyName, Object value) {
        return repository.findOne(propertyName, value);
    }

    @Override
    public Page<T> queryAll(QueryContext context) {
        QueryContext ctx = (null != context) ? context : new QueryContext();
        Map<String, Object> conditions = repository
            .convertConditions(ctx.getConditions());
        conditions.putAll(ctx.getRawConditions());
        return repository.findAll(conditions, ctx.asPageable());
    }

    @Override
    public List<T> queryAll(Map<String, String> conditions) {
        return repository.queryAll(conditions);
    }

    @Override
    public T update(T source) {
        T target = fetchAndUpdateBy(source);
        return repository.save(target);
    }

    @SuppressWarnings("unchecked")
    @Override
    public T updatePropertyIsNotNull(T source) {
        T target = null;
        if (!BeanTool.isEmpty(source, "id")) {
            try {
                target = findOne((ID) PropertyUtils.getProperty(source, "id"));
            } catch (Exception e) {
            }
            if (target != null) {
                BeanTool.copyBeanNotNullProperties(source, target);
                repository.save(target);
            }
        }
        return target;
    }

    @Override
    public Map<String, Object> getListReportModel(Map<String, String> conditions) {
        List<T> items = queryAll(conditions);
        Map<String, Object> model = new HashMap<>();
        model.put("items", items);
        return model;
    }

    @Override
    public InputStream createListReport(
        Map<String, String> conditions,
        InputStream excelTemplate) throws Exception {
        Map<String, Object> model = getListReportModel(conditions);
        try (ByteArrayOutputStream baos = new ByteArrayOutputStream()) {
            Context context = new Context();
            for (Entry<String, Object> entry : model.entrySet()) {
                context.putVar(entry.getKey(), entry.getValue());
            }
            JxlsHelper.getInstance().processTemplate(excelTemplate, baos, context);
            return new ByteArrayInputStream(baos.toByteArray());
        }
    }

    @Override
    public List<T> findAll(Iterable<ID> ids) {
        return repository.findAll(ids);
    }

    @Override
    public List<T> findAll() {
        return repository.findAll();
    }

    @Override
    public List<T> findAll(String propertyName, Object value) {
        return repository.findAll(propertyName, value);
    }

    @Override
    public List<Tuple> findAllTuple(Specification<T> spec) {
        return repository.findAllTuple(spec);
    }

    @Override
    public Tuple findOneTuple(Specification<T> spec) {
        return repository.findOneTuple(spec);
    }

}
