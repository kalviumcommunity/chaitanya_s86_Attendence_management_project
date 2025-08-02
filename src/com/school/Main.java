package com.school;

public class Main {
    public static void main(String[] args) {
        // Students
        Student[] students = new Student[2];
        students[0] = new Student("Alice", 101);
        students[1] = new Student("Bob", 102);

        // Courses
        Course[] courses = new Course[2];
        courses[0] = new Course("Java Programming", "Mr. Sharma");
        courses[1] = new Course("Data Structures", "Ms. Verma");

        System.out.println("\n-- Student Details --");
        for (Student s : students) {
            s.printDetails();
        }

        System.out.println("\n-- Course Details --");
        for (Course c : courses) {
            c.printDetails();
        }
    }
}