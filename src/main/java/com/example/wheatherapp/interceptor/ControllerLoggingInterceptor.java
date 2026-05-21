package com.example.wheatherapp.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class ControllerLoggingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(ControllerLoggingInterceptor.class);

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) {

        long startTime = System.currentTimeMillis();
        request.setAttribute("startTime", startTime);

        if(handler instanceof HandlerMethod handlerMethod) {

            String controllerName = handlerMethod.getBeanType().getSimpleName();
            String methodName = handlerMethod.getMethod().getName();
            logger.info(
                    "Incoming Request -> {} {} | Controller: {} | Method: {}",
                    request.getMethod(),
                    request.getRequestURI(),
                    controllerName,
                    methodName
            );
        }
        return true;
    }


    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex) {

        long startTime =
                (Long) request.getAttribute("startTime");

        long executionTime =
                System.currentTimeMillis() - startTime;

        logger.info(
                "Completed Request -> {} {} | Status: {} | Time: {} ms",
                request.getMethod(),
                request.getRequestURI(),
                response.getStatus(),
                executionTime
        );

        if (ex != null) {
            logger.error(
                    "Exception occurred: {}",
                    ex.getMessage()
            );
        }
    }

}
