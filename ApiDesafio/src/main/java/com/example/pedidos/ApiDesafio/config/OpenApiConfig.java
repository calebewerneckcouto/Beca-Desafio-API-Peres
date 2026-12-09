package com.example.pedidos.ApiDesafio.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI apiPedidos() {
        return new OpenAPI()
                .info(new Info()
                        .title("API de Pedidos")
                        .description("CRUD de pedidos com Spring Boot")
                        .version("1.0"));
    }
}