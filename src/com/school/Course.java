package com.school;

public class Course implements Storable {
    private static int nextId = 1;
    private final int id;
    private String name;
    private String code;
    private int maxCapacity;
    private int currentEnrollment;
    private String section;

    public Course(String name) {
        this.id = nextId++;
        this.name = name != null ? name : "";
        this.code = "";
        this.maxCapacity = 30; // Default capacity
        this.currentEnrollment = 0;
        this.section = "A"; // Default section
    }

    public Course(String name, String code) {
        this.id = nextId++;
        this.name = name != null ? name : "";
        this.code = code != null ? code : "";
        this.maxCapacity = 30; // Default capacity
        this.currentEnrollment = 0;
        this.section = "A"; // Default section
    }

    public Course(String name, String code, int maxCapacity) {
        this.id = nextId++;
        this.name = name != null ? name : "";
        this.code = code != null ? code : "";
        this.maxCapacity = maxCapacity > 0 ? maxCapacity : 30;
        this.currentEnrollment = 0;
        this.section = "A"; // Default section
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

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {
        this.maxCapacity = maxCapacity > 0 ? maxCapacity : 30;
    }

    public int getCurrentEnrollment() {
        return currentEnrollment;
    }

    public void setCurrentEnrollment(int currentEnrollment) {
        this.currentEnrollment = currentEnrollment >= 0 ? currentEnrollment : 0;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section != null ? section : "A";
    }

    public boolean hasCapacity() {
        return currentEnrollment < maxCapacity;
    }

    public int getAvailableSlots() {
        return Math.max(0, maxCapacity - currentEnrollment);
    }

    public void incrementEnrollment() {
        this.currentEnrollment++;
    }

    public void decrementEnrollment() {
        if (this.currentEnrollment > 0) {
            this.currentEnrollment--;
        }
    }

    @Override
    public String toDataString() {
        return id + "," + name + "," + code + "," + maxCapacity + "," + currentEnrollment + "," + section;
    }

    @Override
    public String toString() {
        return "Course{id=" + id + ", name='" + name + "', code='" + code + "'}";
    }

    public void displayCourse() {
        System.out.println("Course ID: " + id + ", Name: " + name + 
                         (code.isEmpty() ? "" : ", Code: " + code) +
                         ", Capacity: " + currentEnrollment + "/" + maxCapacity +
                         ", Section: " + section);
    }
}

