package com.example.restservice.services;

import com.example.restservice.beans.Student;
import com.example.restservice.validator.StudentValidator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {
    private List<Student> students;

    public StudentService() {
        students = new ArrayList<>();
    }

    public List<Student> saveStudents(List<Student> newstudents) {
        for (Student student : newstudents) {
            if (!this.students.contains(student)) {
                this.students.add(student);
            }
        }
        return students;
    }

    public List<Student> getStudents() {
        return students;
    }
}
