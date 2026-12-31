package com.example.studentapi.service;

import com.example.studentapi.entity.Student;
import com.example.studentapi.exception.InvalidQueryException;
import com.example.studentapi.exception.ResourceNotFoundException;
import com.example.studentapi.repository.StudentRepository;
import java.util.List;
import java.util.Set;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
    private static final Set<String> SORT_FIELDS = Set.of("id", "name", "email", "age");
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student create(Student student) {
        student.setId(null);
        return repository.save(student);
    }

    public List<Student> findAll() {
        return repository.findAll();
    }

    public Page<Student> search(String name, Integer minAge, int page, int size, String sortBy, String direction) {
        if (page < 0) throw new InvalidQueryException("page must be 0 or more");
        if (size < 1 || size > 100) throw new InvalidQueryException("size must be between 1 and 100");
        if (!SORT_FIELDS.contains(sortBy)) throw new InvalidQueryException("sortBy must be one of: id, name, email, age");
        if (!"asc".equalsIgnoreCase(direction) && !"desc".equalsIgnoreCase(direction))
            throw new InvalidQueryException("direction must be asc or desc");
        Sort sort = Sort.by("desc".equalsIgnoreCase(direction) ? Sort.Direction.DESC : Sort.Direction.ASC, sortBy);
        return repository.findByNameContainingIgnoreCaseAndAgeGreaterThanEqual(
            name == null ? "" : name, minAge == null ? 0 : minAge, PageRequest.of(page, size, sort));
    }

    public Student findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id " + id));
    }

    public Student update(Long id, Student data) {
        Student student = findById(id);
        student.setName(data.getName());
        student.setEmail(data.getEmail());
        student.setAge(data.getAge());
        return repository.save(student);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}
