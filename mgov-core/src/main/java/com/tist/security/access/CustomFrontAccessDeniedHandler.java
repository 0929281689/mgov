package com.tist.security.access;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.csrf.InvalidCsrfTokenException;
import org.springframework.security.web.csrf.MissingCsrfTokenException;
import org.springframework.stereotype.Component;

/**
 * Front Access Denied Handler
 * 
 * @author MJQ
 */
@Component("customFrontAccessDeniedHandler")
public class CustomFrontAccessDeniedHandler implements AccessDeniedHandler {

    private static final Logger LOGGER = LoggerFactory
        .getLogger(CustomFrontAccessDeniedHandler.class);

    @Override
    public void handle(
        HttpServletRequest request,
        HttpServletResponse response,
        AccessDeniedException exception) throws IOException, ServletException {
        String redirectLocation = "";
        if (exception instanceof MissingCsrfTokenException) {
            redirectLocation = "/security/invalid/csrf";
            LOGGER.info("MissingCsrfTokenException");
        } else if (exception instanceof InvalidCsrfTokenException) {
            redirectLocation = "/security/invalid/csrf";
            LOGGER.info("InvalidCsrfTokenException");
        }

        if ("XMLHttpRequest".equalsIgnoreCase(request.getHeader("X-Requested-With"))) {
            String responseBody = String.format("{\"redirectPage\": \"%s\"}", redirectLocation);
            PrintWriter writer = response.getWriter();
            writer.print(responseBody);
            writer.flush();
            writer.close();
        } else {
            response.sendRedirect(redirectLocation);
        }
    }

}