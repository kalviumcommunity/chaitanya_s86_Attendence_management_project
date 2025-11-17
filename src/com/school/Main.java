package com.school;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the School Management System");
        System.out.println("Part 9: SOLID Service Layer - RegistrationService & AttendanceService Separation");
        System.out.println("========================================\n");

        // Instantiate services with dependency injection
        FileStorageService fileStorageService = new FileStorageService();
        RegistrationService registrationService = new RegistrationService(fileStorageService);
        AttendanceService attendanceService = new AttendanceService(registrationService, fileStorageService);

        // Register students using registrationService
        System.out.println("=== Registering Students ===");
        Student student1 = registrationService.registerStudent("Alice Johnson", 101);
        Student student2 = registrationService.registerStudent("Bob Smith", 102);
        Student student3 = registrationService.registerStudent("Charlie Brown");
        System.out.println("Registered " + registrationService.getStudents().size() + " students.\n");

        // Register teachers using registrationService
        System.out.println("=== Registering Teachers ===");
        Teacher teacher1 = registrationService.registerTeacher("Dr. Sarah Williams", "Mathematics");
        Teacher teacher2 = registrationService.registerTeacher("Prof. Michael Chen", "Computer Science");
        Teacher teacher3 = registrationService.registerTeacher("Ms. Emily Davis", "English");
        System.out.println("Registered " + registrationService.getTeachers().size() + " teachers.\n");

        // Register staff using registrationService
        System.out.println("=== Registering Staff ===");
        Staff staff1 = registrationService.registerStaff("John Anderson", "Administration");
        Staff staff2 = registrationService.registerStaff("Lisa Martinez", "Library");
        Staff staff3 = registrationService.registerStaff("David Wilson", "Maintenance");
        System.out.println("Registered " + registrationService.getStaffMembers().size() + " staff members.\n");

        // Create courses using registrationService
        System.out.println("=== Creating Courses ===");
        Course course1 = registrationService.createCourse("Data Structures", "CS201");
        Course course2 = registrationService.createCourse("Calculus I", "MATH101");
        Course course3 = registrationService.createCourse("English Literature", "ENG101");
        System.out.println("Created " + registrationService.getCourses().size() + " courses.\n");

        // Display school directory using registrationService
        System.out.println("=== School Directory ===");
        displaySchoolDirectory(registrationService);
        System.out.println();

        // Mark attendance using IDs
        System.out.println("=== Marking Attendance ===");
        attendanceService.markAttendance(student1.getId(), course1.getId(), "Present");
        attendanceService.markAttendance(student1.getId(), course2.getId(), "Present");
        attendanceService.markAttendance(student2.getId(), course1.getId(), "Absent");
        attendanceService.markAttendance(student2.getId(), course2.getId(), "Present");
        attendanceService.markAttendance(student3.getId(), course1.getId(), "Present", "2024-01-15");
        System.out.println();

        // Display all attendance records
        attendanceService.displayAllAttendance();
        System.out.println();

        // Save all data
        System.out.println("=== Saving Data ===");
        registrationService.saveAllRegistrations();
        attendanceService.saveAttendanceData();
        System.out.println();

        // Display final summary
        System.out.println("=== Summary ===");
        System.out.println("Total Students: " + registrationService.getStudents().size());
        System.out.println("Total Teachers: " + registrationService.getTeachers().size());
        System.out.println("Total Staff: " + registrationService.getStaffMembers().size());
        System.out.println("Total Courses: " + registrationService.getCourses().size());
        System.out.println("Total Attendance Records: " + attendanceService.getAttendanceRecords().size());
        System.out.println("\nPart 9 implementation complete!");
    }

    public static void displaySchoolDirectory(RegistrationService regService) {
        List<Person> allPeople = regService.getAllPeople();
        
        if (allPeople.isEmpty()) {
            System.out.println("No people registered in the school directory.");
            return;
        }

        System.out.println("\n--- Students ---");
        for (Student student : regService.getStudents()) {
            student.displayStudent();
        }

        System.out.println("\n--- Teachers ---");
        for (Teacher teacher : regService.getTeachers()) {
            teacher.displayTeacher();
        }

        System.out.println("\n--- Staff ---");
        for (Staff staff : regService.getStaffMembers()) {
            staff.displayStaff();
        }

        System.out.println("\n--- Courses ---");
        for (Course course : regService.getCourses()) {
            course.displayCourse();
        }

        System.out.println("\nTotal People: " + allPeople.size());
    }
}
