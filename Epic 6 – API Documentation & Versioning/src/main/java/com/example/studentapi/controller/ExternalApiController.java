package com.example.studentapi.controller;

import com.example.studentapi.config.ApiDocs;
import com.example.studentapi.dto.PostDto;
import com.example.studentapi.dto.PostsResponse;
import com.example.studentapi.service.ExternalApiService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/external/posts")
@Tag(name = "External API v1", description = "Data fetched from the public JSONPlaceholder API and passed on to the caller.")
@SecurityRequirement(name = "bearerAuth")
@ApiResponse(responseCode = "401", description = "Missing, invalid or expired JWT")
public class ExternalApiController {
    private final ExternalApiService service;

    public ExternalApiController(ExternalApiService service) { this.service = service; }

    @Operation(summary = "List external posts",
        description = "GET /api/v1/external/posts. Calls JSONPlaceholder /posts and returns the posts with a count. Optionally filter by userId.")
    @ApiResponse(responseCode = "200", description = "Posts and their count",
        content = @Content(schema = @Schema(implementation = PostsResponse.class)))
    @ApiResponse(responseCode = "502", description = "The external API returned an error or an unexpected response",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.EXTERNAL_BAD_GATEWAY)))
    @ApiResponse(responseCode = "503", description = "The external API is unreachable or timed out",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.EXTERNAL_UNAVAILABLE)))
    @GetMapping
    public PostsResponse list(
            @Parameter(description = "Return only posts written by this user id", example = "1")
            @RequestParam(name = "userId", required = false) Integer userId) {
        List<PostDto> posts = service.getPosts(userId);
        return new PostsResponse(posts.size(), posts);
    }

    @Operation(summary = "Get one external post", description = "GET /api/v1/external/posts/{id}. Returns a single post from JSONPlaceholder.")
    @ApiResponse(responseCode = "200", description = "The post",
        content = @Content(schema = @Schema(implementation = PostDto.class)))
    @ApiResponse(responseCode = "404", description = "The external API has no post with this id",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.EXTERNAL_NOT_FOUND)))
    @ApiResponse(responseCode = "502", description = "The external API returned an error or an unexpected response",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.EXTERNAL_BAD_GATEWAY)))
    @ApiResponse(responseCode = "503", description = "The external API is unreachable or timed out",
        content = @Content(mediaType = "application/json", examples = @ExampleObject(value = ApiDocs.EXTERNAL_UNAVAILABLE)))
    @GetMapping("/{id}")
    public PostDto one(@Parameter(description = "Post id", example = "1") @PathVariable("id") int id) {
        return service.getPost(id);
    }
}
