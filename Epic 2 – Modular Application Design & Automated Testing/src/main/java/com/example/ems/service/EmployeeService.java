package com.example.ems.service;

import java.util.List;

import com.example.ems.exception.DuplicateEmployeeException;
import com.example.ems.exception.EmployeeNotFoundException;
import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.util.Validator;

public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee add(int id, String name, String department, double salary)
            throws DuplicateEmployeeException {
        Validator.requirePositive(id, "Id");
        Validator.requireText(name, "Name");
        Validator.requireText(department, "Department");
        Validator.requirePositive(salary, "Salary");
        if (repository.findById(id).isPresent()) {
            throw new DuplicateEmployeeException("Employee " + id + " already exists");
        }
        Employee employee = new Employee(id, name.trim(), department.trim(), salary);
        repository.save(employee);
        return employee;
    }

    public Employee find(int id) throws EmployeeNotFoundException {
        return repository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee " + id + " not found"));
    }

    public void updateSalary(int id, double salary) throws EmployeeNotFoundException {
        Validator.requirePositive(salary, "Salary");
        find(id).setSalary(salary);
    }

    public void remove(int id) throws EmployeeNotFoundException {
        find(id);
        repository.delete(id);
    }

    public List<Employee> list() {
        return repository.findAll();
    }
}
