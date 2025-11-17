package com.school;

public class Teacher extends Person implements Storable {
    private String subject;

    public Teacher(String name) {
        super(name);
        this.subject = "";
    }

    public Teacher(String name, String subject) {
        super(name);
        this.subject = subject != null ? subject : "";
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject != null ? subject : "";
    }

    @Override
    public String toDataString() {
        return getId() + "," + getName() + "," + subject;
    }

    public void displayTeacher() {
        System.out.println("Teacher ID: " + getId() + ", Name: " + getName() + 
                         (subject.isEmpty() ? "" : ", Subject: " + subject));
    }
}

