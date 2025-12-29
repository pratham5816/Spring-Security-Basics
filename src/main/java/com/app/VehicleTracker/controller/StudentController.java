package com.app.VehicleTracker.controller;

import com.app.VehicleTracker.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    private List<Student> studentList = new ArrayList<>(List.of(new Student(1, "pratham" , 22) , new Student(2, "jai" , 34)));

    @GetMapping("/student")
    public List<Student> getAll() {
        return studentList;
    }

    @PostMapping("/student")
    public Student addStudent(@RequestBody Student student) {
        studentList.add(student);
        return student;
    }

    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }
}
