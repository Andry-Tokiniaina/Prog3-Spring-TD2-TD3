package com.example.restservice.controllers;

import com.example.restservice.beans.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    private final List<Student> students;

    StudentController(List<Student> students) {
        this.students = students;
    }

    StudentController() {
        this.students = new ArrayList<>();
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(@RequestParam String name){
        if(name.isEmpty()){
            return ResponseEntity.status(400).body("Name is empty");
        }
        return ResponseEntity.status(200).body("Welcome "+name);
    }

    @PostMapping("/students")
    public ResponseEntity<List<Student>> students(@RequestParam List<Student> students){
        try {
            for (Student student : students){
                if (!this.students.contains(student)){
                    this.students.add(student);
                }
            }
            return ResponseEntity.status(201).body(this.students);
        }catch (Exception e){
            return ResponseEntity.status(500).build();
        }
    }

    @GetMapping("/students")
    public ResponseEntity<List<Student>> students(@RequestHeader("Accept") String accept){
        try {
            if (accept.isEmpty()){
                return ResponseEntity.status(400).build();
            }
            List<MediaType> mediaTypes = MediaType.parseMediaTypes(accept);
            for(MediaType mediaType : mediaTypes){
                if (mediaType.getType().equals("text/plain") || mediaType.getType().equals("application/json")){
                    return new ResponseEntity<>(this.students, HttpStatus.OK);
                }
            }
            return ResponseEntity.status(501).build();
        } catch (Exception e){
            return ResponseEntity.status(500).build();
        }
    }
}
