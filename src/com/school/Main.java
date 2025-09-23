package com.school;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Alice", "10th Grade");
        Teacher teacher = new Teacher("Mr. Bob", "Mathematics");
        Staff staff = new Staff("Charlie", "Librarian");

        student.displayDetails();
        teacher.displayDetails();
        staff.displayDetails();

        AttendanceRecord attendance = new AttendanceRecord(student.getId(), "2025-09-22", true);
        attendance.displayRecord();
    }
}
