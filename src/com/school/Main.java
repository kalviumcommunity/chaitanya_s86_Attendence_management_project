package com.school;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create Students
        Student student1 = new Student("Alice");
        Student student2 = new Student("Bob");

        // Create Courses
        Course course1 = new Course("Mathematics");
        Course course2 = new Course("Physics");

        // Display students and courses
        student1.displayStudent();
        student2.displayStudent();
        course1.displayCourse();
        course2.displayCourse();

        // Attendance log
        List<AttendanceRecord> attendanceLog = new ArrayList<>();

        // Add attendance records
        attendanceLog.add(new AttendanceRecord(student1.getStudentId(), course1.getCourseId(), "Present"));
        attendanceLog.add(new AttendanceRecord(student2.getStudentId(), course2.getCourseId(), "Absent"));
        attendanceLog.add(new AttendanceRecord(student1.getStudentId(), course2.getCourseId(), "Late")); // Invalid

        // Display records
        System.out.println("\n--- Attendance Records ---");
        for (AttendanceRecord record : attendanceLog) {
            record.displayRecord();
        }
    }
}
