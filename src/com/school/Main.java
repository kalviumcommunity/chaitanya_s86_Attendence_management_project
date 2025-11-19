package com.school;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the School Management System");
        System.out.println("Part 10: Capacity Management & Automatic Section Balancing");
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
        Student student4 = registrationService.registerStudent("Diana Prince", 104);
        Student student5 = registrationService.registerStudent("Eve Wilson", 105);
        Student student6 = registrationService.registerStudent("Frank Miller", 106);
        Student student7 = registrationService.registerStudent("Grace Lee", 107);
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

        // Create courses with capacity using registrationService
        System.out.println("=== Creating Courses with Capacity ===");
        Course course1 = registrationService.createCourse("Data Structures", "CS201", 5); // Small capacity for demo
        Course course2 = registrationService.createCourse("Calculus I", "MATH101", 5);
        Course course3 = registrationService.createCourse("English Literature", "ENG101", 5);
        System.out.println("Created " + registrationService.getCourses().size() + " courses with capacity limits.\n");

        // Display school directory using registrationService
        System.out.println("=== School Directory ===");
        displaySchoolDirectory(registrationService);
        System.out.println();

        // Demonstrate capacity management and automatic section balancing
        System.out.println("=== Course Enrollment with Capacity Management ===");
        System.out.println("\nEnrolling students in Data Structures (Capacity: 5)...");
        
        // Enroll first 5 students to fill Section A
        List<Student> allStudents = registrationService.getStudents();
        for (int i = 0; i < Math.min(5, allStudents.size()); i++) {
            registrationService.enrollStudentInCourse(allStudents.get(i).getId(), course1.getId());
        }
        
        System.out.println("\nEnrolling more students (should create Section B)...");
        // Enroll additional students - should create new sections automatically
        if (allStudents.size() > 5) {
            registrationService.enrollStudentInCourse(allStudents.get(5).getId(), course1.getId());
        }
        if (allStudents.size() > 6) {
            registrationService.enrollStudentInCourse(allStudents.get(6).getId(), course1.getId());
        }
        
        System.out.println("\n=== Course Sections Overview ===");
        displayCourseSections(registrationService, course1.getId());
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
        System.out.println("Total Courses (including sections): " + registrationService.getCourses().size());
        System.out.println("Total Attendance Records: " + attendanceService.getAttendanceRecords().size());
        
        // Display capacity summary
        System.out.println("\n=== Capacity Summary ===");
        for (Course course : registrationService.getCourses()) {
            if (course.getSection().equals("A")) { // Only show base courses
                int totalEnrollment = registrationService.getTotalEnrollment(course.getId());
                int sectionCount = registrationService.getCourseSections(course.getId()).size();
                System.out.println(course.getName() + " (" + course.getCode() + "): " +
                                 totalEnrollment + " students enrolled across " + sectionCount + " section(s)");
            }
        }
        
        System.out.println("\nPart 10 implementation complete!");
    }

    public static void displayCourseSections(RegistrationService regService, int courseId) {
        Course baseCourse = regService.findCourseById(courseId);
        if (baseCourse == null) {
            System.out.println("Course not found.");
            return;
        }

        List<Course> sections = regService.getCourseSections(courseId);
        System.out.println("\nCourse: " + baseCourse.getName() + " (" + baseCourse.getCode() + ")");
        System.out.println("Total Enrollment: " + regService.getTotalEnrollment(courseId));
        System.out.println("Number of Sections: " + sections.size());
        
        for (Course section : sections) {
            System.out.println("  Section " + section.getSection() + ": " + 
                             section.getCurrentEnrollment() + "/" + section.getMaxCapacity() + " students");
        }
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
