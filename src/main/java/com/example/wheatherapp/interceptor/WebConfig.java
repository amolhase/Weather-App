package com.example.wheatherapp.interceptor;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
* Register interceptor
* */

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final ControllerLoggingInterceptor interceptor;

    public WebConfig(ControllerLoggingInterceptor controllerLoggingInterceptor) {
        this.interceptor = controllerLoggingInterceptor;
    }

    @Override
    public void addInterceptors(
            InterceptorRegistry registry) {

        registry.addInterceptor(interceptor)
                .addPathPatterns("/**");
    }
}
