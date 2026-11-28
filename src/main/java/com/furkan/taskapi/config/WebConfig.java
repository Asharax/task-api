package com.furkan.taskapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    // The API has no HTML home page, so send visitors of "/" to the interactive docs.
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addRedirectViewController("/", "/swagger-ui.html");
    }

    @Bean
    public OpenAPI taskApiOpenApi() {
        return new OpenAPI().info(new Info()
                .title("task-api")
                .version("0.0.1")
                .description("Small REST API for managing tasks: Java 11, Spring Boot 2.7, Spring Data JPA, "
                        + "Bean Validation and optimistic locking. Data is in-memory (H2) and resets on restart."));
    }
}
