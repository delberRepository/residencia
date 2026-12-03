
package com.domusuniversia.residencia.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {

        return new WebMvcConfigurer() {

            @Override
            public void addCorsMappings(CorsRegistry registry) {

                registry.addMapping("/api/**")
                        .allowedOrigins(
                                "https://delberrepository.github.io"
                        )
                        .allowedMethods(
                                "POST",
                                "OPTIONS"
                        )
                        .allowedHeaders(
                                "Content-Type",
                                "Authorization"
                        )
                        .allowCredentials(false)
                        .maxAge(3600);
            }
        };
    }
}
