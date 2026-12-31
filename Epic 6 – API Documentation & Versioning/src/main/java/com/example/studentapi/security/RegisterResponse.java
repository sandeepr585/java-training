package com.example.studentapi.security;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "The newly created user. The password is never returned.")
public record RegisterResponse(
    @Schema(description = "Generated user id", example = "5") Long id,
    @Schema(description = "Email address", example = "user@example.com") String email,
    @Schema(description = "Role assigned at registration", example = "USER") String role) {}
