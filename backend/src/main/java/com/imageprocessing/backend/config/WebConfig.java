package com.imageprocessing.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(
            ResourceHandlerRegistry registry) {

        registry.addResourceHandler("/outputs/**")
                .addResourceLocations("file:outputs/");
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry.addMapping("/outputs/**")
                .allowedOrigins("http://localhost:5173");
    }
}