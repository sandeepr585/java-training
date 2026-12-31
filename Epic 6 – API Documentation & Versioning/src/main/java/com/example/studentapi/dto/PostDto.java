package com.example.studentapi.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "A post fetched from the external JSONPlaceholder API")
public record PostDto(
    @Schema(description = "Id of the user who wrote the post", example = "1") Integer userId,
    @Schema(description = "Post id", example = "1") Integer id,
    @Schema(description = "Post title", example = "sunt aut facere repellat provident") String title,
    @Schema(description = "Post body", example = "quia et suscipit suscipit recusandae") String body) {}
