package com.example.restservice.beans;


import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Student {
    private String id;
    private String firstName;
    private String lastName;
    private int age;

    @Override
    public String toString() {
        return firstName+" "+lastName;
    }
}
