package com.tist.service.impl;

import javax.annotation.Resource;

import com.tist.domain.AppHelp;
import com.tist.domain.AppHelpStatus;
import com.tist.repository.BaseRepository;
import com.tist.service.AppHelpProcessService;
import com.tist.service.CrudServiceImpl;
import com.tist.service.LazyProcessService;

public abstract class LazyProcessServiceImpl<T extends AppHelp>
    extends CrudServiceImpl<T, String> implements LazyProcessService<T> {

    @Resource
    private AppHelpProcessService appProcessService;

    private BaseRepository<T, String> repository;

    @Override
    public void setRepository(BaseRepository<T, String> repository) {
        super.setRepository(repository);
        this.repository = repository;
    }

    @Override
    public T save(T source) {
        T target = fetchAndUpdateBy(source);
        appProcessService.checkAndAssign(target);
        return repository.save(target);
    }

    @Override
    public T update(T source) {
        T target = fetchAndUpdateBy(source);
        appProcessService.checkAndAssign(target);
        return repository.save(target);
    }

    @Override
    public T sendToTownshipOffice(T source) {
        T target = fetchAndUpdateBy(source);
        target.setStatus(AppHelpStatus.公所初審中);
        appProcessService.checkAndAssign(target);
        return repository.save(target);
    }

    @Override
    public T townshipOfficeAgree(T source) {
        T target = fetchAndUpdateBy(source);
        target.setStatus(AppHelpStatus.公所初審結案);
        appProcessService.checkAndAssign(target);
        return repository.save(target);
    }

    @Override
    public T townshipOfficeReject(T source) {
        T target = fetchAndUpdateBy(source);
        target.setStatus(AppHelpStatus.公所退件);
        appProcessService.checkAndAssign(target);
        return repository.save(target);
    }

    @Override
    public T sendCentralGov(T source) {
        T target = fetchAndUpdateBy(source);
        target.setStatus(AppHelpStatus.拋轉);
        appProcessService.checkAndAssign(target);
        return repository.save(target);
    }

}
