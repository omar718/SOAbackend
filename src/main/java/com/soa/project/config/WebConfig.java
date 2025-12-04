package com.soa.project.config;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // Map /posters/** to your Desktop posters folder
        registry.addResourceHandler("/posters/**")
                .addResourceLocations("file:C:/Users/Asus/Desktop/posters/")
                .setCachePeriod(3600);
    }
}