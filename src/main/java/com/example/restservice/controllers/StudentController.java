package com.example.restservice.controllers;

import com.example.restservice.beans.Student;
import com.example.restservice.services.StudentService;
import com.example.restservice.validator.StudentValidator;
import com.example.restservice.exception.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    private final StudentService studentService;
    private final StudentValidator studentValidator;

    public StudentController(StudentService studentService, StudentValidator studentValidator) {
        this.studentService = studentService;
        this.studentValidator = studentValidator;
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(@RequestParam String name){
        if(name.isEmpty()){
            return ResponseEntity.status(400).body("Name is empty");
        }
        return ResponseEntity.status(200).body("Welcome "+name);
    }

    @PostMapping
    public ResponseEntity<List<Student>> saveStudents(@RequestBody List<Student> students) {
        try {
            for (Student student : students) {
                studentValidator.postValidate(student);
            }
            List<Student> saved = studentService.saveStudents(students);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (ValidationException ve) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping
    public ResponseEntity<List<Student>> getStudents(@RequestHeader("Accept") String accept) {
        try {
            studentValidator.getValidate(accept);
            return ResponseEntity.ok(studentService.getStudents());
        } catch (ValidationException ve) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
