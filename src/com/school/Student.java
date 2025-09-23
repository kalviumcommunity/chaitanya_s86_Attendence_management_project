package com.school;

public class Student extends Person implements Storable {
    private String gradeLevel;

    public Student(String id, String name, String gradeLevel) {
        super(id, name);
        this.gradeLevel = gradeLevel;
    }

    public String getGradeLevel() {
        return gradeLevel;
    }

    public void displayDetails() {
        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Grade Level: " + gradeLevel);
        System.out.println("---");
    }

    @Override
    public String toDataString() {
        return getId() + "," + getName() + "," + gradeLevel;
    }
}