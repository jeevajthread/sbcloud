package com.jthread.sbdemo.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student Service API")
                        .version("1.0")
                        .description("API documentation for Student Service in Spring Boot 3")
                        .contact(new Contact()
                                .name("Jeeva @ CCE")
                                .email("support@cce.com")
                                .url("https://cce.com")));
    }
}