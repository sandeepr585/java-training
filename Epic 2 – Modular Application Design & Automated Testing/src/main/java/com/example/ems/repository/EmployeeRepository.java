package com.example.ems.repository;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.example.ems.model.Employee;

public class EmployeeRepository {
    private final Map<Integer, Employee> employees = new LinkedHashMap<>();

    public void save(Employee e) { employees.put(e.getId(), e); }
    public Optional<Employee> findById(int id) { return Optional.ofNullable(employees.get(id)); }
    public List<Employee> findAll() { return new ArrayList<>(employees.values()); }
    public void delete(int id) { employees.remove(id); }
}
