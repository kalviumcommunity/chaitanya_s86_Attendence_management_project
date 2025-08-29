package com.school;

public class Course {
    private static int nextId = 100;
    private int courseId;
    private String courseName;

    // Constructor
    public Course(String courseName) {
        this.courseId = nextId++;
        this.courseName = courseName;
    }

    // Getters
    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    // Display Method
    public void displayCourse() {
        System.out.println("Course ID: " + courseId + ", Name: " + courseName);
    }
}
