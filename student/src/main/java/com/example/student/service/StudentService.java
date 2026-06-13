package com.example.student.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.example.student.entity.Student;
import com.example.student.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    public void saveStudent(Student student) {
        repo.save(student);
    }

    public Student getStudentById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteStudent(Long id) {

        repo.deleteById(id);

        repo.flush();

        long count = repo.count();

        System.out.println("Count = " + count);

        if (count == 0) {

            jdbcTemplate.execute("ALTER TABLE student AUTO_INCREMENT = 1");

            System.out.println("AUTO_INCREMENT Reset");
        }
    }
}