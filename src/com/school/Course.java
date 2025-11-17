package com.school;

public class Course implements Storable {
    private static int nextId = 1;
    private final int id;
    private String name;
    private String code;

    public Course(String name) {
        this.id = nextId++;
        this.name = name != null ? name : "";
        this.code = "";
    }

    public Course(String name, String code) {
        this.id = nextId++;
        this.name = name != null ? name : "";
        this.code = code != null ? code : "";
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name != null ? name : "";
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code != null ? code : "";
    }

    @Override
    public String toDataString() {
        return id + "," + name + "," + code;
    }

    @Override
    public String toString() {
        return "Course{id=" + id + ", name='" + name + "', code='" + code + "'}";
    }

    public void displayCourse() {
        System.out.println("Course ID: " + id + ", Name: " + name + 
                         (code.isEmpty() ? "" : ", Code: " + code));
    }
}

