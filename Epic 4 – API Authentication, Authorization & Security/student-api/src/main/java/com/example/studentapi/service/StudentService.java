package com.example.studentapi.service;

import com.example.studentapi.entity.Student;
import com.example.studentapi.exception.ResourceNotFoundException;
import com.example.studentapi.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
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
