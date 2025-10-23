package org.example.controller;


import org.example.model.Student;
import org.example.service.studentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("api/students")
public class studentController {


    @GetMapping
    public ResponseEntity<List<Student>> searchAllStudents()
    {
        List<Student> students = studentService.getAllStudents();
        return ResponseEntity.ok(students);
    }

}
