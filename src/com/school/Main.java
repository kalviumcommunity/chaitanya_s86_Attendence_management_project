package com.school;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Create lists
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("S1", "Alice", "10th Grade"));
        students.add(new Student("S2", "Bob", "11th Grade"));

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(new Course("C1", "Mathematics"));
        courses.add(new Course("C2", "Science"));

        ArrayList<AttendanceRecord> records = new ArrayList<>();
        records.add(new AttendanceRecord("S1", "C1", "Present"));
        records.add(new AttendanceRecord("S2", "C2", "Absent"));

        // Show details on console
        for (Student s : students) {
            s.displayDetails();
        }

        // Save to files
        FileStorageService storage = new FileStorageService();
        storage.saveData(students, "students.txt");
        storage.saveData(courses, "courses.txt");
        storage.saveData(records, "attendance_log.txt");

        System.out.println("Data saved successfully!");
    }
}
