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