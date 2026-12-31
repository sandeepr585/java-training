package com.example.studentapi.security;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Credentials used to register or log in")
public record AuthRequest(
    @Schema(description = "Email address (stored in lower case)", example = "user@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Email is required") @Email(message = "Invalid email") String email,
    @Schema(description = "Password, 8 to 72 characters", example = "<your-password>", minLength = 8, maxLength = 72, requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Password is required") @Size(min = 8, max = 72, message = "Password must be 8-72 characters") String password) {}
