package com.school;

public class Student extends Person implements Storable {
    private String gradeLevel;

    public Student(String id, String name, String gradeLevel) {
        super(id, name);
        this.gradeLevel = gradeLevel;
    }

    @Override
    public String toDataString() {
        return getId() + "," + getName() + "," + gradeLevel;
    }
}
