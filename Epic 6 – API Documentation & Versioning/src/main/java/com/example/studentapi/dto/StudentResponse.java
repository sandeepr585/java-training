package com.example.studentapi.dto;

import com.example.studentapi.entity.Student;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "A student as returned by API version 1")
public record StudentResponse(
    @Schema(description = "Generated id", example = "1") Long id,
    @Schema(description = "Full name", example = "Asha Reddy") String name,
    @Schema(description = "Email address", example = "asha@example.com") String email,
    @Schema(description = "Age in years", example = "21") Integer age) {

    public static StudentResponse from(Student s) {
        return new StudentResponse(s.getId(), s.getName(), s.getEmail(), s.getAge());
    }
}
