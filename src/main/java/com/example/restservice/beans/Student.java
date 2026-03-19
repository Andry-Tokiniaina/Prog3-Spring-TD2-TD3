package com.example.restservice.beans;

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
