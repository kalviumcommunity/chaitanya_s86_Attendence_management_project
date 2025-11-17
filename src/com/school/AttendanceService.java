package com.school;

import java.util.ArrayList;
import java.util.List;

public class AttendanceService {
    private final RegistrationService registrationService;
    private final FileStorageService fileStorageService;
    private final List<AttendanceRecord> attendanceRecords;

    public AttendanceService(RegistrationService registrationService, FileStorageService fileStorageService) {
        this.registrationService = registrationService;
        this.fileStorageService = fileStorageService;
        this.attendanceRecords = new ArrayList<>();
    }

    public boolean markAttendance(int studentId, int courseId, String status) {
        Student student = registrationService.findStudentById(studentId);
        Course course = registrationService.findCourseById(courseId);

        if (student == null) {
            System.out.println("Error: Student with ID " + studentId + " not found.");
            return false;
        }

        if (course == null) {
            System.out.println("Error: Course with ID " + courseId + " not found.");
            return false;
        }

        AttendanceRecord record = new AttendanceRecord(student, courseId, status);
        attendanceRecords.add(record);
        return true;
    }

    public boolean markAttendance(int studentId, int courseId, String status, String date) {
        Student student = registrationService.findStudentById(studentId);
        Course course = registrationService.findCourseById(courseId);

        if (student == null) {
            System.out.println("Error: Student with ID " + studentId + " not found.");
            return false;
        }

        if (course == null) {
            System.out.println("Error: Course with ID " + courseId + " not found.");
            return false;
        }

        AttendanceRecord record = new AttendanceRecord(student, courseId, status, date);
        attendanceRecords.add(record);
        return true;
    }

    public List<AttendanceRecord> getAttendanceRecords() {
        return new ArrayList<>(attendanceRecords);
    }

    public void displayAllAttendance() {
        if (attendanceRecords.isEmpty()) {
            System.out.println("No attendance records found.");
            return;
        }

        System.out.println("\n=== Attendance Records ===");
        for (AttendanceRecord record : attendanceRecords) {
            record.displayRecord();
        }
    }

    public void saveAttendanceData() {
        if (attendanceRecords.isEmpty()) {
            return;
        }

        List<String> data = new ArrayList<>();
        for (AttendanceRecord record : attendanceRecords) {
            String line = record.getPerson().getId() + "," + 
                         record.getCourseId() + "," + 
                         record.getStatus() + "," + 
                         record.getDate();
            data.add(line);
        }

        fileStorageService.saveStringsToFile(data, "attendance.txt");
        System.out.println("Attendance data saved successfully.");
    }
}

