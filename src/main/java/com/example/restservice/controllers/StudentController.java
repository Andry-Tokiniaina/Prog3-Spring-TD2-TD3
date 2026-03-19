package com.example.restservice.controllers;

import com.example.restservice.beans.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    private List<Student> students;

    StudentController(List<Student> students) {
        this.students = students;
    }

    StudentController() {
        this.students = new ArrayList<>();
    }

    @GetMapping("/welcome")
    public String welcome(@RequestParam String name){
        return "welcome "+name;
    }

    @PostMapping("/students")
    public List<Student> students(@RequestParam List<Student> students){
        for (Student student : students){
            if (!this.students.contains(student)){
                this.students.add(student);
            }
        }
        return this.students;
    }

    @GetMapping("/students")
    public List<Student> students(@RequestHeader("Accept") String accept){
        try {
            List<MediaType> mediaTypes = MediaType.parseMediaTypes(accept);
            for(MediaType mediaType : mediaTypes){
                if (mediaType.getType().equals("text/plain")){
                    return this.students;
                }
            }
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST);
        } catch (Exception e){
            throw new RuntimeException("Format unsupported");
        }
    }
}
