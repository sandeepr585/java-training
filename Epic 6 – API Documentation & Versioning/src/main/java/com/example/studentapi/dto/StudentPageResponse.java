package com.example.studentapi.dto;

import com.example.studentapi.entity.Student;
import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;
import org.springframework.data.domain.Page;

@Schema(description = "One page of students (API version 2)")
public record StudentPageResponse(
    @Schema(description = "Students on this page") List<StudentResponseV2> content,
    @Schema(description = "Current page number, starting at 0", example = "0") int page,
    @Schema(description = "Requested page size", example = "10") int size,
    @Schema(description = "Total students matching the filters", example = "42") long totalElements,
    @Schema(description = "Total number of pages", example = "5") int totalPages) {

    public static StudentPageResponse from(Page<Student> p) {
        return new StudentPageResponse(p.getContent().stream().map(StudentResponseV2::from).toList(),
            p.getNumber(), p.getSize(), p.getTotalElements(), p.getTotalPages());
    }
}
