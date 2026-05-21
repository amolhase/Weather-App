package com.example.wheatherapp.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RequestValidationInterceptor
        implements HandlerInterceptor {

    /**
     * we can define request payload validation logic in preHandle method
     * */

    private static final Logger logger = LoggerFactory.getLogger(RequestValidationInterceptor.class);

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) throws Exception {

        logger.info("Request validation interceptor execution start");
        String apiKey =
                request.getHeader("X-API-KEY");

        if (apiKey == null || apiKey.isBlank()) {

            response.setStatus(
                    HttpServletResponse.SC_BAD_REQUEST);

            response.getWriter()
                    .write("Missing API Key");

            return false;
        }

        logger.info("Request validation interceptor execution finished");
        return true;
    }
}
