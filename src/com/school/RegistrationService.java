package com.school;

import java.util.ArrayList;
import java.util.List;

public class RegistrationService {
    private final FileStorageService fileStorageService;
    private final List<Student> students;
    private final List<Teacher> teachers;
    private final List<Staff> staffMembers;
    private final List<Course> courses;

    public RegistrationService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
        this.students = new ArrayList<>();
        this.teachers = new ArrayList<>();
        this.staffMembers = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public Student registerStudent(String name) {
        Student student = new Student(name);
        students.add(student);
        return student;
    }

    public Student registerStudent(String name, int rollNumber) {
        Student student = new Student(name, rollNumber);
        students.add(student);
        return student;
    }

    public Teacher registerTeacher(String name) {
        Teacher teacher = new Teacher(name);
        teachers.add(teacher);
        return teacher;
    }

    public Teacher registerTeacher(String name, String subject) {
        Teacher teacher = new Teacher(name, subject);
        teachers.add(teacher);
        return teacher;
    }

    public Staff registerStaff(String name) {
        Staff staff = new Staff(name);
        staffMembers.add(staff);
        return staff;
    }

    public Staff registerStaff(String name, String department) {
        Staff staff = new Staff(name, department);
        staffMembers.add(staff);
        return staff;
    }

    public Course createCourse(String name) {
        Course course = new Course(name);
        courses.add(course);
        return course;
    }

    public Course createCourse(String name, String code) {
        Course course = new Course(name, code);
        courses.add(course);
        return course;
    }

    public List<Student> getStudents() {
        return new ArrayList<>(students);
    }

    public List<Teacher> getTeachers() {
        return new ArrayList<>(teachers);
    }

    public List<Staff> getStaffMembers() {
        return new ArrayList<>(staffMembers);
    }

    public List<Course> getCourses() {
        return new ArrayList<>(courses);
    }

    public Student findStudentById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public Teacher findTeacherById(int id) {
        for (Teacher teacher : teachers) {
            if (teacher.getId() == id) {
                return teacher;
            }
        }
        return null;
    }

    public Staff findStaffById(int id) {
        for (Staff staff : staffMembers) {
            if (staff.getId() == id) {
                return staff;
            }
        }
        return null;
    }

    public Course findCourseById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    public List<Person> getAllPeople() {
        List<Person> allPeople = new ArrayList<>();
        allPeople.addAll(students);
        allPeople.addAll(teachers);
        allPeople.addAll(staffMembers);
        return allPeople;
    }

    public void saveAllRegistrations() {
        fileStorageService.saveToFile(students, "students.txt");
        fileStorageService.saveToFile(teachers, "teachers.txt");
        fileStorageService.saveToFile(staffMembers, "staff.txt");
        fileStorageService.saveToFile(courses, "courses.txt");
        System.out.println("All registrations saved successfully.");
    }
}

