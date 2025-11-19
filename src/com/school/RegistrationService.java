package com.school;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RegistrationService {
    private final FileStorageService fileStorageService;
    private final List<Student> students;
    private final List<Teacher> teachers;
    private final List<Staff> staffMembers;
    private final List<Course> courses;
    // Map to track student enrollments: courseId -> list of studentIds
    private final Map<Integer, List<Integer>> courseEnrollments;
    // Map to track course sections: courseId -> list of sections (Course objects)
    private final Map<Integer, List<Course>> courseSections;

    public RegistrationService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
        this.students = new ArrayList<>();
        this.teachers = new ArrayList<>();
        this.staffMembers = new ArrayList<>();
        this.courses = new ArrayList<>();
        this.courseEnrollments = new HashMap<>();
        this.courseSections = new HashMap<>();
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
        // Initialize enrollment tracking for this course
        courseEnrollments.put(course.getId(), new ArrayList<>());
        // Initialize section tracking - first section is the course itself
        List<Course> sections = new ArrayList<>();
        sections.add(course);
        courseSections.put(course.getId(), sections);
        return course;
    }

    public Course createCourse(String name, String code) {
        Course course = new Course(name, code);
        courses.add(course);
        // Initialize enrollment tracking for this course
        courseEnrollments.put(course.getId(), new ArrayList<>());
        // Initialize section tracking - first section is the course itself
        List<Course> sections = new ArrayList<>();
        sections.add(course);
        courseSections.put(course.getId(), sections);
        return course;
    }

    public Course createCourse(String name, String code, int maxCapacity) {
        Course course = new Course(name, code, maxCapacity);
        courses.add(course);
        // Initialize enrollment tracking for this course
        courseEnrollments.put(course.getId(), new ArrayList<>());
        // Initialize section tracking - first section is the course itself
        List<Course> sections = new ArrayList<>();
        sections.add(course);
        courseSections.put(course.getId(), sections);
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

    /**
     * Enrolls a student in a course with automatic section balancing.
     * If the course is at capacity, a new section is automatically created.
     */
    public boolean enrollStudentInCourse(int studentId, int courseId) {
        Student student = findStudentById(studentId);
        Course baseCourse = findCourseById(courseId);

        if (student == null) {
            System.out.println("Error: Student with ID " + studentId + " not found.");
            return false;
        }

        if (baseCourse == null) {
            System.out.println("Error: Course with ID " + courseId + " not found.");
            return false;
        }

        // Check if student is already enrolled in this course
        List<Integer> enrolledStudents = courseEnrollments.get(courseId);
        if (enrolledStudents != null && enrolledStudents.contains(studentId)) {
            System.out.println("Student " + student.getName() + " (ID: " + studentId + 
                             ") is already enrolled in course " + baseCourse.getName());
            return false;
        }

        // Get all sections for this course
        List<Course> sections = courseSections.get(courseId);
        if (sections == null) {
            sections = new ArrayList<>();
            sections.add(baseCourse);
            courseSections.put(courseId, sections);
        }

        // Find a section with available capacity
        Course availableSection = findAvailableSection(sections);

        if (availableSection == null) {
            // All sections are full, create a new section
            availableSection = createNewSection(baseCourse, sections);
            if (availableSection == null) {
                System.out.println("Error: Could not create a new section for course " + baseCourse.getName());
                return false;
            }
            System.out.println("Course " + baseCourse.getName() + " is at capacity. " +
                             "Created new section: " + availableSection.getSection());
        }

        // Enroll student in the available section
        enrolledStudents = courseEnrollments.get(courseId);
        if (enrolledStudents == null) {
            enrolledStudents = new ArrayList<>();
            courseEnrollments.put(courseId, enrolledStudents);
        }
        enrolledStudents.add(studentId);
        availableSection.incrementEnrollment();

        System.out.println("Enrolled " + student.getName() + " (ID: " + studentId + 
                         ") in " + baseCourse.getName() + " - Section " + availableSection.getSection() +
                         " (Enrollment: " + availableSection.getCurrentEnrollment() + "/" + 
                         availableSection.getMaxCapacity() + ")");
        return true;
    }

    /**
     * Finds a section with available capacity, balancing across sections.
     */
    private Course findAvailableSection(List<Course> sections) {
        if (sections == null || sections.isEmpty()) {
            return null;
        }

        // Find section with most available slots (for better balancing)
        Course bestSection = null;
        int maxAvailableSlots = -1;

        for (Course section : sections) {
            if (section.hasCapacity()) {
                int availableSlots = section.getAvailableSlots();
                if (availableSlots > maxAvailableSlots) {
                    maxAvailableSlots = availableSlots;
                    bestSection = section;
                }
            }
        }

        return bestSection;
    }

    /**
     * Creates a new section for a course when all existing sections are full.
     */
    private Course createNewSection(Course baseCourse, List<Course> sections) {
        // Determine next section letter
        char nextSectionLetter = (char) ('A' + sections.size());
        if (nextSectionLetter > 'Z') {
            System.out.println("Warning: Maximum sections (26) reached for course " + baseCourse.getName());
            return null;
        }

        String sectionName = String.valueOf(nextSectionLetter);
        
        // Create new section with same properties as base course
        Course newSection = new Course(baseCourse.getName(), baseCourse.getCode(), baseCourse.getMaxCapacity());
        newSection.setSection(sectionName);
        
        // Add to sections list
        sections.add(newSection);
        
        // Also add to main courses list
        courses.add(newSection);
        
        System.out.println("Created new section " + sectionName + " for course " + baseCourse.getName() + 
                         " (Capacity: " + newSection.getMaxCapacity() + ")");
        
        return newSection;
    }

    /**
     * Gets all sections for a given course.
     */
    public List<Course> getCourseSections(int courseId) {
        List<Course> sections = courseSections.get(courseId);
        return sections != null ? new ArrayList<>(sections) : new ArrayList<>();
    }

    /**
     * Gets enrollment count for a course (across all sections).
     */
    public int getTotalEnrollment(int courseId) {
        List<Integer> enrolledStudents = courseEnrollments.get(courseId);
        return enrolledStudents != null ? enrolledStudents.size() : 0;
    }

    /**
     * Gets list of student IDs enrolled in a course.
     */
    public List<Integer> getEnrolledStudents(int courseId) {
        List<Integer> enrolledStudents = courseEnrollments.get(courseId);
        return enrolledStudents != null ? new ArrayList<>(enrolledStudents) : new ArrayList<>();
    }

    public void saveAllRegistrations() {
        fileStorageService.saveToFile(students, "students.txt");
        fileStorageService.saveToFile(teachers, "teachers.txt");
        fileStorageService.saveToFile(staffMembers, "staff.txt");
        // Save all course sections
        List<Course> allCourseSections = new ArrayList<>();
        for (List<Course> sections : courseSections.values()) {
            allCourseSections.addAll(sections);
        }
        fileStorageService.saveToFile(allCourseSections, "courses.txt");
        System.out.println("All registrations saved successfully.");
    }
}

