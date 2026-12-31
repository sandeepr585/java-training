package com.example.studentapi.security;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Result of a successful login")
public record LoginResponse(
    @Schema(description = "Signed JWT access token. Send it as 'Authorization: Bearer <token>'. Expires after one hour by default.",
            example = "eyJhbGciOiJIUzUxMiJ9.<payload>.<signature>") String token) {}
