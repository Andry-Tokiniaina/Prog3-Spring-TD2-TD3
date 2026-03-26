package com.example.restservice.services;

import com.example.restservice.beans.Student;
import lombok.Getter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Getter
@Service
public class StudentService {
    private final List<Student> students;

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

}
