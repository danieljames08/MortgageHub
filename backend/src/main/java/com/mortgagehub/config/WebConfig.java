package com.mortgagehub.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CORS: browsers block a page served from http://localhost:4200 (Angular) from calling
 * http://localhost:8080 (this API) because the ORIGIN (scheme + host + port) differs.
 * The API must opt in by sending Access-Control-Allow-* headers. This class does that.
 * CORS is enforced by the BROWSER; curl and Postman ignore it.
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                .allowedOrigins("http://localhost:4200")
                .allowedMethods("GET", "POST", "PUT", "PATCH", "DELETE", "OPTIONS");
    }
}
