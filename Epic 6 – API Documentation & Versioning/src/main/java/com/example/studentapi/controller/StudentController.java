package com.example.studentapi.controller;

import com.example.studentapi.config.ApiDocs;
import com.example.studentapi.dto.StudentRequest;
import com.example.studentapi.dto.StudentResponse;
import com.example.studentapi.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/students")
@Tag(name = "Students v1", description = "Version 1 of the student API. Stable; clients should migrate to v2 when ready.")
@SecurityRequirement(name = "bearerAuth")
@ApiResponse(responseCode = "401", description = "Missing, invalid or expired JWT")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @Operation(summary = "Create a student",
        description = "POST /api/v1/students. Saves a new student. The email must be unique. Requires a Bearer JWT (USER or ADMIN).")
    @ApiResponse(responseCode = "201", description = "Student created",
        content = @Content(schema = @Schema(implementation = StudentResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation failed; body maps each field to its message",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.VALIDATION)))
    @ApiResponse(responseCode = "409", description = "A student with this email already exists",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.CONFLICT)))
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse create(@Valid @RequestBody StudentRequest request) {
        return StudentResponse.from(service.create(request.toEntity()));
    }

    @Operation(summary = "List all students",
        description = "GET /api/v1/students. Returns every student as a plain array. For paging, filtering and sorting use GET /api/v2/students.")
    @ApiResponse(responseCode = "200", description = "All students")
    @GetMapping
    public List<StudentResponse> list() {
        return service.findAll().stream().map(StudentResponse::from).toList();
    }

    @Operation(summary = "Get one student", description = "GET /api/v1/students/{id}. Returns the student with the given id.")
    @ApiResponse(responseCode = "200", description = "The student",
        content = @Content(schema = @Schema(implementation = StudentResponse.class)))
    @ApiResponse(responseCode = "404", description = "No student with this id",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.NOT_FOUND)))
    @GetMapping("/{id}")
    public StudentResponse get(@Parameter(description = "Student id", example = "1") @PathVariable Long id) {
        return StudentResponse.from(service.findById(id));
    }

    @Operation(summary = "Update a student", description = "PUT /api/v1/students/{id}. Replaces name, email and age of an existing student.")
    @ApiResponse(responseCode = "200", description = "Student updated",
        content = @Content(schema = @Schema(implementation = StudentResponse.class)))
    @ApiResponse(responseCode = "400", description = "Validation failed",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.VALIDATION)))
    @ApiResponse(responseCode = "404", description = "No student with this id",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.NOT_FOUND)))
    @ApiResponse(responseCode = "409", description = "Another student already uses this email",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.CONFLICT)))
    @PutMapping("/{id}")
    public StudentResponse update(@Parameter(description = "Student id", example = "1") @PathVariable Long id,
                                  @Valid @RequestBody StudentRequest request) {
        return StudentResponse.from(service.update(id, request.toEntity()));
    }

    @Operation(summary = "Delete a student", description = "DELETE /api/v1/students/{id}. ADMIN only.")
    @ApiResponse(responseCode = "204", description = "Student deleted")
    @ApiResponse(responseCode = "403", description = "Logged in, but the role is not ADMIN")
    @ApiResponse(responseCode = "404", description = "No student with this id",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.NOT_FOUND)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Parameter(description = "Student id", example = "1") @PathVariable Long id) {
        service.delete(id);
    }
}
