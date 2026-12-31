package com.example.studentapi.dto;

import com.example.studentapi.entity.Student;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "A student as returned by API version 2. Breaking change: 'name' is now 'fullName'.")
public record StudentResponseV2(
    @Schema(description = "Generated id", example = "1") Long id,
    @Schema(description = "Full name (called 'name' in v1)", example = "Asha Reddy") String fullName,
    @Schema(description = "Email address", example = "asha@example.com") String email,
    @Schema(description = "Age in years", example = "21") Integer age) {

    public static StudentResponseV2 from(Student s) {
        return new StudentResponseV2(s.getId(), s.getName(), s.getEmail(), s.getAge());
    }
}
