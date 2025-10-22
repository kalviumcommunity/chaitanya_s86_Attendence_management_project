package com.school;

public class Teacher extends Person {
    private final String subject;

    public Teacher(String name, String subject) {
        super(name);
        this.subject = subject;
    }

    public String getSubject() {
        return subject;
    }

    @Override
    public void displayDetails() {
        System.out.println("Teacher ID: " + getId() + ", Name: " + getName() + ", Subject: " + subject);
    }
}
