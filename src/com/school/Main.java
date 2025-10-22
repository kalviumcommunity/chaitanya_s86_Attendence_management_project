package com.school;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the School Management System");
        System.out.println("Demonstration: Polymorphic Directory & Attendance Log\n");

        // Create a heterogeneous directory of people
        List<Person> directory = new ArrayList<>();
        Student student1 = new Student("Alice", 101);
        Student student2 = new Student("Bob", 102);
        Teacher teacher1 = new Teacher("Dr. Smith", "Mathematics");
        Staff staff1 = new Staff("Janitor Joe", "Maintenance");

        directory.add(student1);
        directory.add(student2);
        directory.add(teacher1);
        directory.add(staff1);

        // School Directory (polymorphic display)
        System.out.println("=== School Directory ===");
        for (Person p : directory) {
            p.displayDetails();
        }

        // Attendance log using Person references
        List<AttendanceRecord> attendanceLog = new ArrayList<>();
        Course course1 = new Course("Mathematics");
        Course course2 = new Course("Physics");

        attendanceLog.add(new AttendanceRecord(student1, course1.getCourseId(), "Present", "2025-10-22"));
        attendanceLog.add(new AttendanceRecord(student2, course2.getCourseId(), "Absent", "2025-10-22"));
        attendanceLog.add(new AttendanceRecord(teacher1, course1.getCourseId(), "Present", "2025-10-22"));

        System.out.println("\n=== Attendance Log ===");
        for (AttendanceRecord record : attendanceLog) {
            record.displayRecord();
        }
    }
}
