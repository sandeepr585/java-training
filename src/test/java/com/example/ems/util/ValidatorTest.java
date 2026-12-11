package com.example.ems.util;

import static org.junit.jupiter.api.Assertions.*;

import com.example.ems.exception.InvalidEmployeeException;
import org.junit.jupiter.api.Test;

class ValidatorTest {
    @Test
    void acceptsSmallestPositive() {
        assertDoesNotThrow(() -> Validator.requirePositive(0.01, "Salary"));
    }

    @Test
    void rejectsZeroNanAndInfinity() {
        for (double v : new double[] {0, Double.NaN, Double.POSITIVE_INFINITY}) {
            assertThrows(InvalidEmployeeException.class, () -> Validator.requirePositive(v, "Salary"));
        }
    }
}
