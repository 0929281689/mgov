package com.tist.web.api;

import java.util.stream.Collectors;

import javax.validation.Valid;

import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.tist.bean.api.AppResult;
import com.tist.constant.Code;
import com.tist.domain.AppHelp;
import com.tist.service.CrudService;

/**
 * 共用版介接申請案
 * 
 * @author Franky
 *
 * @param <S>
 * @param <T>
 */
public abstract class AbstractAppController<S extends CrudService<T, String>, T extends AppHelp> {

    /** 申請案對應的service */
    private S service;

    @PostMapping("save")
    public AppResult save(
        @Valid @ModelAttribute("main") T main,
        BindingResult bindingResult) {
        AppResult result = new AppResult();
        if (bindingResult.hasErrors()) {
            result.setCode(Code.BEAN_VALIDATION_FAIL);
            String message = bindingResult
                .getAllErrors()
                .stream()
                .map(ObjectError::getDefaultMessage)
                .collect(Collectors.joining(","));
            result.setMessage(message);
        } else {
            T target = service.save(main);
            if (target != null) {
                result.setCode(Code.OK);
                result.setMessage("成功");
                result.setAppNo(target.getAppNo());
            } else {
                result.setCode(Code.SAVE_FAIL);
                result.setMessage("儲存失敗");
            }
        }

        return result;
    }

    public S getService() {
        return service;
    }

    public void setService(S service) {
        this.service = service;
    }

}
