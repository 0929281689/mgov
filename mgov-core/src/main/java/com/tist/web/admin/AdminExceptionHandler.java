package com.tist.web.admin;

import java.util.HashMap;
import java.util.Map;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.tist.util.JsonUtils;

/**
 * 後台例外處理
 * 
 * @author Franky
 */
@ControllerAdvice("com.tist.web.admin")
public class AdminExceptionHandler {

    private static final Logger LOGGER = LoggerFactory.getLogger(AdminExceptionHandler.class);

    @Resource
    private Environment env;

    @ModelAttribute("debug")
    public boolean isDebug() {
        return env.acceptsProfiles("dev");
    }

    /**
     * 處理所有例外
     * 
     * @param request
     * @param exception
     * @return
     */
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    @ExceptionHandler(Exception.class)
    public ModelAndView handleError(HttpServletRequest request, Exception exception) {

        LOGGER.error(
            "URL:" + request.getRequestURL() + ",Exception:" + exception.getLocalizedMessage());
        String requestedWith = request.getHeader("X-Requested-With");
        ModelAndView mav = new ModelAndView();
        if (StringUtils.isEmpty(requestedWith)) {
            mav.addObject("exception", exception);
            mav.addObject("url", request.getRequestURL());
            mav.addObject("debug", isDebug());
            mav.setViewName("admin/error");
        } else {
            Map<String, Object> error = new HashMap<>();
            error.put("error", true);
            if (isDebug()) {
                error.put("exception", exception);
            }
            try {
                mav.addObject("errorJson", JsonUtils.stringify(error));
            } catch (JsonProcessingException e) {
                LOGGER.warn(e.getLocalizedMessage());
            }
            mav.setViewName("admin/error-json");
        }
        return mav;
    }
}
