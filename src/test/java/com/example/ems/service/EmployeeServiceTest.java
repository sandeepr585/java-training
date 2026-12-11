package com.example.ems.service;

import static org.junit.jupiter.api.Assertions.*;

import com.example.ems.exception.*;
import com.example.ems.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EmployeeServiceTest {
    private EmployeeService service;

    @BeforeEach
    void setUp() throws DuplicateEmployeeException {
        service = new EmployeeService(new EmployeeRepository());
        service.add(1, "Asha", "IT", 50000);
    }

    @Test
    void findsAddedEmployee() throws EmployeeNotFoundException {
        assertEquals("Asha", service.find(1).getName());
    }

    @Test
    void updatesSalary() throws EmployeeNotFoundException {
        service.updateSalary(1, 60000);
        assertEquals(60000, service.find(1).getSalary());
    }

    @Test
    void removesEmployee() throws EmployeeNotFoundException {
        service.remove(1);
        assertTrue(service.list().isEmpty());
    }

    @Test
    void rejectsDuplicateId() {
        assertThrows(DuplicateEmployeeException.class, () -> service.add(1, "Ravi", "HR", 100));
    }

    @Test
    void throwsWhenMissing() {
        assertThrows(EmployeeNotFoundException.class, () -> service.find(99));
        assertThrows(EmployeeNotFoundException.class, () -> service.remove(99));
    }

    @Test
    void rejectsInvalidInput() {
        assertThrows(InvalidEmployeeException.class, () -> service.add(0, "A", "IT", 1));
        assertThrows(InvalidEmployeeException.class, () -> service.add(2, " ", "IT", 1));
        assertThrows(InvalidEmployeeException.class, () -> service.add(2, "A", null, 1));
        assertThrows(InvalidEmployeeException.class, () -> service.updateSalary(1, -5));
    }
}
