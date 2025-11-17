package com.school;

public class Student extends Person implements Storable {
    private int rollNumber;

    // Constructor
    public Student(String name) {
        super(name);
        this.rollNumber = -1; // unknown by default
    }

    public Student(String name, int rollNumber) {
        super(name);
        this.rollNumber = rollNumber;
    }

    // Getter for backward-compatible id (studentId)
    public int getStudentId() {
        return getId();
    }

    public String getName() {
        return super.getName();
    }

    public int getRollNumber() {
        return rollNumber;
    }

    @Override
    public String toDataString() {
        return getId() + "," + getName() + "," + rollNumber;
    }

    // Polymorphic display
    public void displayStudent() {
        if (rollNumber > 0) {
            System.out.println("Student ID: " + getId() + ", Name: " + getName() + ", Roll No: " + rollNumber);
        } else {
            System.out.println("Student ID: " + getId() + ", Name: " + getName());
        }
    }
}
