package com.school;

import java.util.ArrayList;
import java.util.List;

public class School {
    private String name;
    private List<Student> students;
    private List<Teacher> teachers;
    private List<Staff> staff;
    private List<Course> courses;

    public School(String name) {
        this.name = name;
        this.students = new ArrayList<>();
        this.teachers = new ArrayList<>();
        this.staff = new ArrayList<>();
        this.courses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void addStaff(Staff staffMember) {
        staff.add(staffMember);
    }

    public void addCourse(Course course) {
        courses.add(course);
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<Teacher> getTeachers() {
        return teachers;
    }

    public List<Staff> getStaff() {
        return staff;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void displaySchoolInfo() {
        System.out.println("School: " + name);
        System.out.println("Students: " + students.size());
        System.out.println("Teachers: " + teachers.size());
        System.out.println("Staff: " + staff.size());
        System.out.println("Courses: " + courses.size());
    }
}
