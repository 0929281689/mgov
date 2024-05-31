package com.tist.service.impl;

import java.util.List;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.tist.domain.MobileDevice;
import com.tist.repository.MobileDeviceRepository;
import com.tist.service.CrudServiceImpl;
import com.tist.service.MobileDeviceService;
import com.tist.service.UserService;
import com.tist.util.BeanTool;

@Transactional
@Service("com.tist.service.impl.MobileDeviceServiceImpl")
public class MobileDeviceServiceImpl extends CrudServiceImpl<MobileDevice, String>
    implements MobileDeviceService {
    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[] {
        "id",
        "uuid",
        "createUserId",
        "createTime" };

    @Resource
    private UserService userService;

    @Resource
    private MobileDeviceRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public MobileDevice fetchAndUpdateBy(MobileDevice source) {
        if (null == source) {
            return null;
        }

        BeanTool.mergeEntityTypeFields(source, userService, "owner");

        if (StringUtils.isEmpty(source.getId())) {
            source.setId(null);
            return source;
        }

        MobileDevice target = repository.findOne("uuid", source.getUuid());
        if (null == target) {
            source.setId(null);
            return source;
        }
        BeanTool.copyBeanNotNullProperties(source, target);
        return target;
    }

    @Override
    public List<MobileDevice> findAllByOwnerId(String id) {
        return repository.findAllByOwnerId(id);
    }

}
