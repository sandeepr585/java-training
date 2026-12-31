package com.example.studentapi.dto;

import com.example.studentapi.entity.Student;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "Data needed to create or update a student")
public record StudentRequest(
    @Schema(description = "Full name of the student", example = "Asha Reddy", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Name is required") String name,
    @Schema(description = "Unique email address", example = "asha@example.com", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "Email is required") @Email(message = "Email is invalid") String email,
    @Schema(description = "Age in years, minimum 16", example = "21", minimum = "16", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "Age is required") @Min(value = 16, message = "Age must be at least 16") Integer age) {

    public Student toEntity() {
        Student s = new Student();
        s.setName(name);
        s.setEmail(email);
        s.setAge(age);
        return s;
    }
}
