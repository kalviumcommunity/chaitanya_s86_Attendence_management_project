# 📘 School Attendance Management System

A simple Java console-based application that simulates a basic School Attendance Management System.  
The project is structured in learning sessions, each adding features and improvements.

---

## 📁 Project Structure

chaitanya_s86_Attendence_management_project/
├── src/
│ └── com/
│ └── school/
│ ├── Main.java ← Main entry point (Session 1)
│ └── Student.java ← Student class (Session 2)
├── out/ ← Output folder for compiled classes
└── README.md

yaml
Copy
Edit

---

## 🧑‍🏫 Session 1: Project Setup & Orientation

### ✅ Features:
- Initialized project with Java package structure
- Created `Main.java` with a basic welcome message
- Verified compilation and execution

### 💻 Output:
Welcome to the School Management System
Session 1: Project Setup and Orentration Complete

markdown
Copy
Edit

---

## 🧑‍🎓 Session 2: Student Class & Basic Structure

### ✅ Features:
- Created a `Student` class with:
  - `name` (String)
  - `rollNumber` (int)
  - `isPresent` (boolean)
- Updated `Main.java` to:
  - Create a student object
  - Print student information

### 💻 Output:
Welcome to the School Management System
Session 1: Project Setup and Orentration Complete
Session 2: Student record created and displayed
Student: Name = John, Roll No = 101, Present = true

yaml
Copy
Edit


## Part 3: Constructor Initialization & Auto-ID Generation
- Implemented parameterized constructors in `Student` and `Course` classes for object initialization.
- Utilized `private static` member variables for automatic and unique ID generation.
- Demonstrated the use of the `this` keyword to distinguish instance variables from constructor parameters.
- Changed `Course`'s `courseId` to `int` for simpler auto-generation and updated its display.
- Updated `Main.java` to use constructors and show ID progression.

### How to Run
1. Navigate to the project root directory.
2. Compile: `javac src/com/school/*.java`
3. Run: `java -cp src com.school.Main`

---

## ⚙️ How to Compile and Run

### 1️⃣ Compile all `.java` files:
```bash
javac -d out src/com/school/*.java
2️⃣ Run the program:
bash
Copy
Edit
java -cp out com.school.Main


## Part 4: Data Encapsulation & Attendance Recording Validation
- Applied encapsulation to `Student` and `Course` classes by making fields `private` and adding public `getters`.
- Introduced a new `AttendanceRecord` class with `private` fields, a constructor, and `getters` to store attendance data.
- Implemented basic validation in the `AttendanceRecord` constructor for the attendance status (allowing only "Present" or "Absent").
- Used an `ArrayList` in `Main.java` to store and display `AttendanceRecord` objects.
- Demonstrated retrieving IDs using getters (e.g., `student1.getStudentId()`) when creating records.

### How to Run
1. Navigate to the project root directory.
2. Compile: `javac src/com/school/*.java` (or list individual files including `AttendanceRecord.java`)
3. Run: `java -cp src com.school.Main`

## Part 5: Establishing Students, Teaching & Non-Teaching Staff hierarchy
- Created a base class `Person.java` with common attributes (`id`, `name`), a universal auto-ID generator, and a `displayDetails()` method.
- Modified `Student.java` to inherit from `Person`, using `super()` to call the parent constructor and overriding `displayDetails()` to add student-specific info (e.g., grade level).
- Created `Teacher.java` extending `Person`, adding a `subjectTaught` attribute and its own `displayDetails()`.
- Created `Staff.java` extending `Person`, adding a `role` attribute and its own `displayDetails()`.
- Demonstrated creation and display of `Student`, `Teacher`, and `Staff` objects in `Main.java`.
- Updated `AttendanceRecord` creation to use the inherited `getId()` method.