# School Management System

## Part 10: Capacity Management & Automatic Section Balancing

### Overview
This final part implements capacity management for courses and automatic section balancing. When a course reaches its maximum capacity, the system automatically creates new sections to accommodate additional students.

### Changes Made in Part 10

#### 1. **Enhanced Course Class**
   - Added `maxCapacity` field (default: 30)
   - Added `currentEnrollment` field to track enrolled students
   - Added `section` field to identify course sections (A, B, C, etc.)
   - Added constructor `Course(String name, String code, int maxCapacity)` to set custom capacity
   - Added methods:
     - `hasCapacity()`: Checks if course has available slots
     - `getAvailableSlots()`: Returns number of available slots
     - `incrementEnrollment()`: Increases enrollment count
     - `decrementEnrollment()`: Decreases enrollment count
   - Updated `toDataString()` to include capacity and section information
   - Updated `displayCourse()` to show capacity and section

#### 2. **Enhanced RegistrationService**
   - Added `courseEnrollments` map to track student-course enrollments
   - Added `courseSections` map to track all sections for each course
   - Added `createCourse(String name, String code, int maxCapacity)` method
   - Added `enrollStudentInCourse(int studentId, int courseId)` method:
     - Checks if student is already enrolled
     - Finds section with available capacity (automatic balancing)
     - Creates new section automatically if all sections are full
     - Updates enrollment counts
   - Added `findAvailableSection()` private method for section balancing
   - Added `createNewSection()` private method to create new sections (A-Z)
   - Added `getCourseSections(int courseId)` to retrieve all sections
   - Added `getTotalEnrollment(int courseId)` to get total enrollment across sections
   - Added `getEnrolledStudents(int courseId)` to get list of enrolled student IDs
   - Updated `saveAllRegistrations()` to save all course sections

#### 3. **Updated Main.java**
   - Updated to demonstrate capacity management
   - Creates courses with custom capacity (5 students for demo)
   - Enrolls students to demonstrate automatic section creation
   - Added `displayCourseSections()` method to show section details
   - Added capacity summary in final output

### Key Features

1. **Capacity Management**
   - Each course has a maximum capacity
   - System tracks current enrollment per section
   - Prevents over-enrollment

2. **Automatic Section Balancing**
   - When a section reaches capacity, new sections are created automatically
   - Sections are labeled A, B, C, etc. (up to Z)
   - New enrollments are balanced across sections (prefers sections with most available slots)

3. **Enrollment Tracking**
   - Tracks which students are enrolled in which courses
   - Prevents duplicate enrollments
   - Maintains enrollment counts per section

### Example Output

```
=== Course Enrollment with Capacity Management ===

Enrolling students in Data Structures (Capacity: 5)...
Enrolled Alice Johnson (ID: 1) in Data Structures - Section A (Enrollment: 1/5)
Enrolled Bob Smith (ID: 2) in Data Structures - Section A (Enrollment: 2/5)
Enrolled Charlie Brown (ID: 3) in Data Structures - Section A (Enrollment: 3/5)
Enrolled Diana Prince (ID: 4) in Data Structures - Section A (Enrollment: 4/5)
Enrolled Eve Wilson (ID: 5) in Data Structures - Section A (Enrollment: 5/5)

Enrolling more students (should create Section B)...
Created new section B for course Data Structures (Capacity: 5)
Course Data Structures is at capacity. Created new section: B
Enrolled Frank Miller (ID: 6) in Data Structures - Section B (Enrollment: 1/5)
Enrolled Grace Lee (ID: 7) in Data Structures - Section B (Enrollment: 2/5)

=== Course Sections Overview ===

Course: Data Structures (CS201)
Total Enrollment: 7
Number of Sections: 2
  Section A: 5/5 students
  Section B: 2/5 students
```

### courses.txt Format

The courses.txt file now includes capacity and section information:
```
id,name,code,maxCapacity,currentEnrollment,section
1,Data Structures,CS201,5,5,A
4,Data Structures,CS201,5,2,B
2,Calculus I,MATH101,5,0,A
3,English Literature,ENG101,5,0,A
```

### Git Operations

#### Branch Creation
```bash
git checkout -b part-10
```

#### Commit Changes
```bash
git add .
git commit -m "feat: Implement course capacity management and conclude project (Part 10)"
git push -u origin part-10
```

#### Merge to Main (after PR approval)
```bash
git checkout main
git pull origin main
git merge part-10
git push origin main
```

### Submission Checklist

- [x] Created `part-10` branch
- [x] Course.java updated with capacity management fields and methods
- [x] RegistrationService.java enhanced with enrollment tracking and section balancing
- [x] Automatic section creation implemented
- [x] Main.java updated to demonstrate capacity management
- [x] All files compile successfully
- [x] Program runs and demonstrates automatic section creation
- [x] courses.txt shows capacity and section information
- [x] README.md updated with Part 10 documentation

### Notes

- Default course capacity is 30 students if not specified
- Sections are automatically created when capacity is reached
- Maximum of 26 sections (A-Z) per course
- Enrollment is balanced across sections for optimal distribution
- Each section maintains its own enrollment count

---

## Part 9: SOLID Service Layer - RegistrationService & AttendanceService Separation

### Overview
This part implements the Single Responsibility Principle (SRP) by separating registration and attendance management into dedicated services.

### Changes Made in Part 9

#### 1. **Created Base Classes**
   - **Person.java**: Abstract base class for all people in the system (Student, Teacher, Staff)
   - **Storable.java**: Interface for classes that can be persisted to files with `toDataString()` method

#### 2. **Updated/Created Entity Classes**
   - **Student.java**: Now implements `Storable` interface with `toDataString()` method
   - **Teacher.java**: New class extending `Person`, implementing `Storable` with subject field
   - **Staff.java**: New class extending `Person`, implementing `Storable` with department field
   - **Course.java**: New class implementing `Storable` for course management

#### 3. **Created Service Layer**
   - **FileStorageService.java**: Handles all file I/O operations (save, load, append)
   - **RegistrationService.java**: 
     - Manages lists of Students, Teachers, Staff, and Courses
     - Provides registration methods: `registerStudent()`, `registerTeacher()`, `registerStaff()`, `createCourse()`
     - Provides lookup methods: `findStudentById()`, `findCourseById()`, etc.
     - Provides getter methods: `getStudents()`, `getTeachers()`, `getStaffMembers()`, `getCourses()`
     - Provides `getAllPeople()` method returning `List<Person>`
     - Provides `saveAllRegistrations()` to persist all data to files
   - **AttendanceService.java**: 
     - Refactored to depend on `RegistrationService` (dependency injection via constructor)
     - Updated `markAttendance(int studentId, int courseId, String status)` to use `registrationService` for lookups
     - Removed private helper methods for student/course lookup
     - Provides `saveAttendanceData()` to persist attendance records

#### 4. **Refactored Main.java**
   - Instantiates `FileStorageService`, `RegistrationService`, and `AttendanceService` with proper dependency injection
   - Uses `registrationService` methods to create and register students, teachers, staff, and courses
   - Updated `displaySchoolDirectory()` to accept `RegistrationService` and use `regService.getAllPeople()`
   - Updated calls to `attendanceService.markAttendance()` to use the version that accepts IDs
   - Calls `registrationService.saveAllRegistrations()` and `attendanceService.saveAttendanceData()` to persist data

### File Structure

```
src/com/school/
├── Person.java              (Base class)
├── Storable.java            (Interface)
├── Student.java             (Implements Storable)
├── Teacher.java             (Implements Storable)
├── Staff.java               (Implements Storable)
├── Course.java              (Implements Storable)
├── AttendanceRecord.java    (Data class)
├── FileStorageService.java  (File I/O service)
├── RegistrationService.java (Registration management)
├── AttendanceService.java   (Attendance management)
└── Main.java                (Application entry point)
```

### Generated Files

When the application runs, the following files are generated in the project root:
- `students.txt`: Student registration data
- `teachers.txt`: Teacher registration data
- `staff.txt`: Staff registration data
- `courses.txt`: Course data
- `attendance.txt`: Attendance records

### Usage Instructions

#### Compilation
```bash
javac -d out src/com/school/*.java
```

#### Execution
```bash
java -cp out com.school.Main
```

### Key Design Principles Applied

1. **Single Responsibility Principle (SRP)**
   - `RegistrationService`: Responsible only for managing registrations
   - `AttendanceService`: Responsible only for managing attendance
   - `FileStorageService`: Responsible only for file operations

2. **Dependency Injection**
   - `RegistrationService` depends on `FileStorageService`
   - `AttendanceService` depends on `RegistrationService` and `FileStorageService`
   - Dependencies are injected via constructors

3. **Separation of Concerns**
   - Registration logic separated from attendance logic
   - File operations abstracted into a dedicated service
   - Entity classes focused on their data representation

### Example Output

```
Welcome to the School Management System
Part 9: SOLID Service Layer - RegistrationService & AttendanceService Separation
========================================

=== Registering Students ===
Registered 3 students.

=== Registering Teachers ===
Registered 3 teachers.

=== Registering Staff ===
Registered 3 staff members.

=== Creating Courses ===
Created 3 courses.

=== School Directory ===
[Displays all registered students, teachers, staff, and courses]

=== Marking Attendance ===
[Attendance records are created]

=== Attendance Records ===
[Displays all attendance records]

=== Saving Data ===
All registrations saved successfully.
Attendance data saved successfully.
```

### Git Operations

#### Branch Creation
```bash
git checkout -b part-09
```

#### Commit Changes
```bash
git add .
git commit -m "feat: Apply SRP with RegistrationService and refined AttendanceService (Part 9)"
git push -u origin part-09
```

#### Merge to Main (after PR approval)
```bash
git checkout main
git pull origin main
git merge part-09
git push origin main
```

### Submission Checklist

- [x] Created `part-09` branch
- [x] Teacher.java and Staff.java implement Storable with toDataString()
- [x] RegistrationService.java created with all required methods
- [x] AttendanceService.java refactored with dependency on RegistrationService
- [x] Main.java refactored to use new service layer
- [x] All files compile successfully
- [x] Program runs and generates teachers.txt and staff.txt
- [x] README.md updated with Part 9 documentation

### Notes

- The `Person` class uses a static counter for ID generation
- All entity classes that implement `Storable` provide a `toDataString()` method for file persistence
- The service layer follows SOLID principles, particularly the Single Responsibility Principle
- Dependency injection ensures loose coupling between services

