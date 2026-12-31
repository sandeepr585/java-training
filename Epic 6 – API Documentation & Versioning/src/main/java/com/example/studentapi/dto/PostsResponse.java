package com.example.studentapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import java.util.List;

@Schema(description = "List of external posts with a count")
public record PostsResponse(
    @Schema(description = "Number of posts returned", example = "10") int count,
    @Schema(description = "The posts") List<PostDto> posts) {}
