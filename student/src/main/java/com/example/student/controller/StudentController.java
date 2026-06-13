package com.example.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.student.entity.Student;
import com.example.student.service.StudentService;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    // Display all students
    @GetMapping("/")
    public String viewHomePage(Model model) {

        model.addAttribute("students",
                service.getAllStudents());

        return "index";
    }

    // Show Add Student Form
    @GetMapping("/add")
    public String showAddForm(Model model) {

        model.addAttribute("student",
                new Student());

        return "new_student";
    }

    // Save Student
    @PostMapping("/save")
    public String saveStudent(
            @ModelAttribute("student") Student student) {

        service.saveStudent(student);

        return "redirect:/";
    }

    // Show Edit Form
    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable Long id,
            Model model) {

        Student student =
                service.getStudentById(id);

        model.addAttribute(
                "student",
                student);

        return "update_student";
    }

    // Update Student
    @PostMapping("/update")
    public String updateStudent(
            @ModelAttribute Student student) {

        service.saveStudent(student);

        return "redirect:/";
    }

    // Delete Student
    @GetMapping("/delete/{id}")
    public String deleteStudent(
            @PathVariable Long id) {

        service.deleteStudent(id);

        return "redirect:/";
    }
}