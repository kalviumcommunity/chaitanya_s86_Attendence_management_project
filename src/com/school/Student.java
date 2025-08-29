package com.school;

public class Student {
    private static int nextId = 1;
    private int studentId;
    private String name;

    // Constructor
    public Student(String name) {
        this.studentId = nextId++;
        this.name = name;
    }

    // Getters
    public int getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    // Display Method
    public void displayStudent() {
        System.out.println("Student ID: " + studentId + ", Name: " + name);
    }
}
