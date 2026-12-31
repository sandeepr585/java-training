package com.example.studentapi.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Student API",
        version = "2.0",
        description = "Student management REST API secured with JWT. "
            + "Version 1 lives under /api/v1 and version 2 under /api/v2. "
            + "To call protected endpoints: register, log in at POST /api/auth/login, "
            + "click Authorize and paste the token."),
    servers = @Server(url = "http://localhost:8080", description = "Local development"))
@SecurityScheme(
    name = "bearerAuth",
    type = SecuritySchemeType.HTTP,
    scheme = "bearer",
    bearerFormat = "JWT",
    description = "Paste the token returned by POST /api/auth/login (do not type the word Bearer).")
public class OpenApiConfig {}
