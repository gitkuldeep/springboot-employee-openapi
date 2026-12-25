package com.example.employee.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.*;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI employeeOpenAPI() {
        return new OpenAPI().info(new Info().title("Employee Management API").version("1.0.0").description("CRUD REST API using Java 17 and Spring Boot"));
    }

    @Bean
    public GroupedOpenApi employeeGroup() {
        return GroupedOpenApi.builder().group("employees").pathsToMatch("/api/employees/**", "/api/employees").build();
    }
}
