package com.tist.service.impl;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.transaction.Transactional;

import org.springframework.stereotype.Service;

import com.tist.domain.AppHelpPerson;
import com.tist.repository.AppHelpPersonRepository;
import com.tist.service.AppHelpPersonService;
import com.tist.service.CountryCodeService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.SysConfigService;
import com.tist.util.BeanTool;

@Transactional
@Service("com.tist.service.impl.AppHelpPersonServiceImpl")
public class AppHelpPersonServiceImpl extends CrudServiceImpl<AppHelpPerson, String>
    implements AppHelpPersonService {

    @Resource
    private SysConfigService sysConfigService;

    @Resource
    private CountryCodeService countryCodeService;

    @Resource
    private AppHelpPersonRepository repository;

    @PostConstruct
    public void init() {
        super.setRepository(repository);
    }

    @Override
    public AppHelpPerson fetchAndUpdateBy(AppHelpPerson source) {
        if (null == source) {
            return null;
        }

        source.setId(null);

        BeanTool.mergeEntityTypeFields(
            source,
            sysConfigService,
            "nateCode",
            "marry",
            "eduLevel");

        BeanTool.mergeEntityTypeFields(
            source,
            countryCodeService,
            "zapCity",
            "zapTown",
            "zapVill",
            "conCity",
            "conTown",
            "conVill");

        AppHelpPerson target = repository.findOne("personId", source.getPersonId());

        if (null == target) {
            target = source;
        } else {
            // 申請人個資比較特殊，所有申請單共用，為了避免蓋掉沒填的欄位址更新有值的
            BeanTool.copyBeanNotNullProperties(source, target);
        }
        return target;
    }

}
