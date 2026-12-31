package com.example.studentapi.controller;

import com.example.studentapi.config.ApiDocs;
import com.example.studentapi.dto.StudentPageResponse;
import com.example.studentapi.dto.StudentResponseV2;
import com.example.studentapi.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v2/students")
@Tag(name = "Students v2", description = "Version 2. Differences from v1: 'name' is renamed to 'fullName' and the list is paginated. v1 stays available.")
@SecurityRequirement(name = "bearerAuth")
@ApiResponse(responseCode = "401", description = "Missing, invalid or expired JWT")
public class StudentV2Controller {
    private final StudentService service;

    public StudentV2Controller(StudentService service) {
        this.service = service;
    }

    @Operation(summary = "Get one student (v2)",
        description = "GET /api/v2/students/{id}. Same as v1 except the name field is called fullName.")
    @ApiResponse(responseCode = "200", description = "The student",
        content = @Content(schema = @Schema(implementation = StudentResponseV2.class)))
    @ApiResponse(responseCode = "404", description = "No student with this id",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.NOT_FOUND)))
    @GetMapping("/{id}")
    public StudentResponseV2 get(@Parameter(description = "Student id", example = "1") @PathVariable Long id) {
        return StudentResponseV2.from(service.findById(id));
    }

    @Operation(summary = "Search students with paging and sorting (v2)",
        description = "GET /api/v2/students. Returns one page of students. Filter by part of the name (case-insensitive) and minimum age; sort by id, name, email or age.")
    @ApiResponse(responseCode = "200", description = "A page of students",
        content = @Content(schema = @Schema(implementation = StudentPageResponse.class)))
    @ApiResponse(responseCode = "400", description = "Invalid page, size, sortBy or direction",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.BAD_QUERY)))
    @GetMapping
    public StudentPageResponse search(
            @Parameter(description = "Return only students whose name contains this text (case-insensitive)", example = "asha")
            @RequestParam(required = false) String name,
            @Parameter(description = "Return only students at least this old", example = "18")
            @RequestParam(required = false) Integer minAge,
            @Parameter(description = "Page number, starting at 0", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Page size, 1 to 100", example = "10")
            @RequestParam(defaultValue = "10") int size,
            @Parameter(description = "Field to sort by", schema = @Schema(allowableValues = {"id", "name", "email", "age"}, defaultValue = "id"))
            @RequestParam(defaultValue = "id") String sortBy,
            @Parameter(description = "Sort direction", schema = @Schema(allowableValues = {"asc", "desc"}, defaultValue = "asc"))
            @RequestParam(defaultValue = "asc") String direction) {
        return StudentPageResponse.from(service.search(name, minAge, page, size, sortBy, direction));
    }
}
