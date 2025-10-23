package org.example.service;

import org.example.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class studentService {

    public static List<Student> getAllStudents(){
        return List.of(
                new Student(1, "Alice", "Bob","alice.bob@gmail.com", "CSE"),
                new Student(2, "Chandra", "Pyla","abc@gmail.com","IT")
        );
    }
}
