package com.example.ems.util;

import com.example.ems.exception.InvalidEmployeeException;

public final class Validator {
    private Validator() { }

    public static void requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new InvalidEmployeeException(field + " must not be empty");
        }
    }

    public static void requirePositive(double value, String field) {
        if (!Double.isFinite(value) || value <= 0) {
            throw new InvalidEmployeeException(field + " must be a positive number");
        }
    }
}
