package com.portfolio.pos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI posOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("POS Checkout API")
                .version("1.0.0")
                .description("REST API for the point-of-sale catalogue, checkout and sales history.")
                .license(new License().name("MIT")));
    }
}
