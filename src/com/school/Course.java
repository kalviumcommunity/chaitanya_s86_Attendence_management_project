package com.school;

public class Course {
    private String courseName;
    private String instructor;

    public Course(String courseName, String instructor) {
        this.courseName = courseName;
        this.instructor = instructor;
    }

    public void printDetails() {
        System.out.println("Course Name: " + courseName + ", Instructor: " + instructor);
    }
}
