package com.coldchain.storage.platform.shared.infrastructure.config;
import io.swagger.v3.oas.models.OpenAPI; import io.swagger.v3.oas.models.info.Info; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;

@Configuration public class OpenApiConfiguration { @Bean public OpenAPI coldChainOpenApi(){return new OpenAPI().info(new Info().title("Ransa - ColdChain Platform API").version("v1").description("Cold storage room and booking operations."));} }
