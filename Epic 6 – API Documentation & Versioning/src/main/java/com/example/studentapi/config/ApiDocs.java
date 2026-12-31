package com.example.studentapi.config;

/** Shared example bodies used in the OpenAPI annotations. */
public final class ApiDocs {
    private ApiDocs() {}
    public static final String VALIDATION = "{\"name\":\"Name is required\",\"age\":\"Age must be at least 16\"}";
    public static final String NOT_FOUND = "{\"error\":\"Student not found with id 999\"}";
    public static final String CONFLICT = "{\"error\":\"Email already exists\"}";
    public static final String BAD_QUERY = "{\"error\":\"sortBy must be one of: id, name, email, age\"}";
    public static final String BAD_LOGIN = "{\"error\":\"Invalid email or password\"}";
    public static final String EXTERNAL_NOT_FOUND = "{\"status\":404,\"error\":\"Post not found\"}";
    public static final String EXTERNAL_BAD_GATEWAY = "{\"status\":502,\"error\":\"External API returned an error\"}";
    public static final String EXTERNAL_UNAVAILABLE = "{\"status\":503,\"error\":\"External API is unavailable or timed out\"}";
}
