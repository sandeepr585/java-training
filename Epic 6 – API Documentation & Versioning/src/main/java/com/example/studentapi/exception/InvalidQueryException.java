package com.example.studentapi.exception;

public class InvalidQueryException extends RuntimeException {
    public InvalidQueryException(String message) { super(message); }
}
