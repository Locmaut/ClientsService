package com.example.clientsservice.ui.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/*GETMapping - обработчик загрузки страницы*/
@Configuration
public class MvcConfig implements WebMvcConfigurer {
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/authorization").setViewName("/authorization"); //2 название html file, 1 - адрес связать
        registry.addViewController("/registration").setViewName("/registration");
        registry.addViewController("/clients").setViewName("/clients");
        registry.addViewController("/accounts").setViewName("/accounts");
        registry.addViewController("/users").setViewName("/users");
    }
}