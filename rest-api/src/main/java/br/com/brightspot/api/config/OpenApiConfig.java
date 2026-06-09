package br.com.brightspot.api.config;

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
                                .info(new Info()
                                                .title("BrightSpot API - Space Connect")
                                                .version("v1")
                                                .description("API para gerenciamento de gadgets, coleta de telemetrias e geração de alertas utilizando IA.")
                                                .contact(new io.swagger.v3.oas.models.info.Contact()
                                                                .name("Equipe BrightSpot")
                                                                .email("corventures2026@gmail.com")))
                                .addSecurityItem(new SecurityRequirement().addList(securitySchemeName))
                                .components(new Components()
                                                .addSecuritySchemes(securitySchemeName,
                                                                new SecurityScheme()
                                                                                .name(securitySchemeName)
                                                                                .type(SecurityScheme.Type.HTTP)
                                                                                .scheme("bearer")
                                                                                .bearerFormat("JWT")))
                                .tags(java.util.Arrays.asList(
                                                new io.swagger.v3.oas.models.tags.Tag().name("Autenticação")
                                                                .description("Endpoints de login e cadastro"),
                                                new io.swagger.v3.oas.models.tags.Tag().name("Gadgets")
                                                                .description("Gerenciamento de gadgets"),
                                                new io.swagger.v3.oas.models.tags.Tag().name("Telemetria")
                                                                .description("Coleta e consulta de telemetrias"),
                                                new io.swagger.v3.oas.models.tags.Tag().name("Alertas")
                                                                .description("Visualização e resolução de alertas")));
        }
}