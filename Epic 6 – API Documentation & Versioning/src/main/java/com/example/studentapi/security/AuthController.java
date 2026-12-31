package com.example.studentapi.security;

import com.example.studentapi.config.ApiDocs;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@Tag(name = "Authentication", description = "Register and log in. These two endpoints are public and need no token.")
public class AuthController {
    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final AuthenticationManager manager;
    private final JwtService jwt;
    public AuthController(UserRepository repo, PasswordEncoder encoder, AuthenticationManager manager, JwtService jwt) {
        this.repo = repo; this.encoder = encoder; this.manager = manager; this.jwt = jwt;
    }

    @Operation(summary = "Register a new user",
        description = "POST /api/auth/register. Creates a user with the USER role. The password is stored hashed (BCrypt). No token needed.")
    @SecurityRequirements
    @ApiResponse(responseCode = "201", description = "User created",
        content = @Content(schema = @Schema(implementation = RegisterResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation failed",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = "{\"email\":\"Invalid email\"}")))
    @ApiResponse(responseCode = "409", description = "Email already registered")
    @PostMapping("/api/auth/register")
    @ResponseStatus(HttpStatus.CREATED)
    public RegisterResponse register(@Valid @RequestBody AuthRequest r) {
        String email = r.email().toLowerCase();
        if (repo.findByEmail(email).isPresent()) throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already registered");
        AppUser u = repo.save(new AppUser(email, encoder.encode(r.password()), "USER"));
        return new RegisterResponse(u.getId(), u.getEmail(), u.getRole());
    }

    @Operation(summary = "Log in and get a JWT",
        description = "POST /api/auth/login. Checks the email and password and returns a signed JWT. Use it as 'Authorization: Bearer <token>' or click Authorize in Swagger UI. No token needed for this call.")
    @SecurityRequirements
    @ApiResponse(responseCode = "200", description = "Login successful",
        content = @Content(schema = @Schema(implementation = LoginResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation failed")
    @ApiResponse(responseCode = "401", description = "Wrong email or password",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.BAD_LOGIN)))
    @PostMapping("/api/auth/login")
    public LoginResponse login(@Valid @RequestBody AuthRequest r) {
        String email = r.email().toLowerCase();
        manager.authenticate(new UsernamePasswordAuthenticationToken(email, r.password()));
        return new LoginResponse(jwt.generate(email));
    }
}
