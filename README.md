# School Management System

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

