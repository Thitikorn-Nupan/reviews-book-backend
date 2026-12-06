package com.ttknp.reviewsbookbackendmodify.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfiguration {
    // work instead @CrossOrigin(origins = "http://localhost:4200")
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            // allow preflight to check which origin is allowed and how do i whitelist “http://localhost:4200” as a qualified origin
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/book/**")
                        .allowedOrigins("http://localhost:4200","www.thitikorn-nupan.com","http://www.thitikorn-nupan.com")
                        .allowedMethods("GET", "POST","PUT","DELETE");
                registry.addMapping("/api/bookType/**")
                        .allowedOrigins("http://localhost:4200","www.thitikorn-nupan.com","http://www.thitikorn-nupan.com")
                        .allowedMethods("GET");
                registry.addMapping("/api/review/**")
                        .allowedOrigins("http://localhost:4200","www.thitikorn-nupan.com","http://www.thitikorn-nupan.com")
                        .allowedMethods("GET", "POST", "PUT", "DELETE");
                registry.addMapping("/api/register/**")
                        .allowedOrigins("http://localhost:4200","www.thitikorn-nupan.com","http://www.thitikorn-nupan.com")
                        .allowedMethods("GET","POST");
                registry.addMapping("/api/file/upload")
                        .allowedOrigins("http://localhost:4200","www.thitikorn-nupan.com","http://www.thitikorn-nupan.com")
                        .allowedMethods("POST");
            }
        };
    }
}