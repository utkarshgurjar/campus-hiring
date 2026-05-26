package com.campus.hiring.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bfhlOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("BFHL Campus Hiring REST API")
                        .description("Production-ready, highly optimized REST API built for campus hiring qualification assignments. Features advanced string parsing, arithmetic processors, type-segregated arrays, and alternate casing builders.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Utkarsh Pratap Singh Gurjar")
                                .email("utkarshpratap231041@acropolis.in"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
    }
}
