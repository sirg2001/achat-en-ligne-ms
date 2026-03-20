package com.groupeisi.company.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Achat En Ligne - API Documentation",
                description = "Microservice de gestion des achats et ventes en ligne",
                version = "1.0.0",
                contact = @Contact(
                        name = "GroupeISI",
                        email = "contact@groupeisi.com"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Serveur de développement")
        }
)
@SecurityScheme(
        name = "bearerAuth",
        description = "Authentification JWT - Entrez votre token au format: Bearer {token}",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class SwaggerConfig {
    // La configuration est gérée par les annotations OpenAPI ci-dessus
}
