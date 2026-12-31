package com.example.studentapi.exception;

import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestControllerAdvice
public class QueryExceptionHandler {
    @ExceptionHandler(InvalidQueryException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> invalidQuery(InvalidQueryException ex) {
        return Map.of("error", ex.getMessage());
    }
}
