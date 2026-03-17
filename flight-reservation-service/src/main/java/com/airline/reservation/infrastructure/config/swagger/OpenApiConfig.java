package com.airline.reservation.infrastructure.config.swagger;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        final String securitySchemeName = "bearerAuth";

        return new OpenAPI()
                // 1. Información general de la API
                .info(new Info()
                        .title("API de Reservas de Vuelos")
                        .version("1.0.0")
                        .description("Microservicio de reservas basado en Arquitectura Hexagonal y comunicación por eventos (Kafka)."))

                // 2. Requerir el esquema de seguridad globalmente
                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))

                // 3. Definir el componente de seguridad (JWT Bearer)
                .components(new Components()
                        .addSecuritySchemes(securitySchemeName, new SecurityScheme()
                                .name(securitySchemeName)
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")));
    }
}
