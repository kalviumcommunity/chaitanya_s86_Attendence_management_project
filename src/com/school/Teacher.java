package com.school;

public class Teacher extends Person implements Storable {
    private String subjectTaught;

    public Teacher(String id, String name, String subjectTaught) {
        super(id, name);
        this.subjectTaught = subjectTaught;
    }

    public String getSubjectTaught() {
        return subjectTaught;
    }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Subject Taught: " + subjectTaught + ", Role: Teacher");
    }

    @Override
    public String toDataString() {
        return getId() + "," + getName() + "," + subjectTaught;
    }
}
