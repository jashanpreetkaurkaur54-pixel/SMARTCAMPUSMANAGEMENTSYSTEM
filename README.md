# Smart Campus Management System

![Java](https://img.shields.io/badge/Language-Java-orange)
![Status](https://img.shields.io/badge/Status-Analysis%20Complete-blue)
![Topic](https://img.shields.io/badge/Domain-Education%20Management-green)

## Project Description

The Smart Campus Management System is a console-based Java application designed to manage batches, students, and academic analytics for a campus. It provides a simple menu-driven interface for adding batches, registering students, displaying batch and student details, updating and deleting student records, and generating batch and campus-level analytics.

This project is ideal for semester submission, GitHub portfolio presentation, and resume inclusion because it demonstrates core Java programming skills, object-oriented design, and academic domain modeling.

## Features

- Add new batches to the campus
- Display all batches
- Add student records to a selected batch
- Display all students in a batch
- Search for a student by roll number
- Update an existing student's details
- Delete a student record
- Generate batch analytics such as topper, average, pass/fail count
- Generate campus analytics including overall topper and best performing batch

## Technologies Used

- Java SE
- `java.util.Scanner` for input handling
- Console I/O for user interaction

## Java Concepts Covered

- Classes and objects
- Constructors
- Methods and return types
- Arrays for fixed-size storage
- Control flow: loops and conditional statements
- Object composition
- Simple validation and null checks

## Project Modules

- `Main` — menu system and entry point
- `Campus` — campus-level operations and analytics
- `Batch` — batch-level student management
- `Student` — student entity and grade calculation logic

## Folder Structure

Current project layout:

```
CampusManagementSystem/
│
├── Main.java
├── Campus.java
├── Batch.java
├── Student.java
```

Recommended professional structure:

```
CampusManagementSystem/
│
├── src/
│   ├── Main.java
│   ├── Campus.java
│   ├── Batch.java
│   ├── Student.java
│
├── docs/
│   ├── README.md
│
├── database/         # recommended for future persistence files
├── screenshots/      # recommended for sample output images
├── README.md
```

## Class Structure

### `Main.java`
- Entry point of the program
- Displays the main menu
- Reads user choices
- Calls operations in `Campus` and `Batch`
- Uses `Scanner` for input

### `Campus.java`
- Contains `Batch[] batches` and `batchCount`
- Adds and displays batches
- Searches batches by name
- Performs campus analytics across all batches
- Detects duplicate batch names

### `Batch.java`
- Stores `String batchName`
- Contains `Student[] students` and `studentCount`
- Adds, displays, searches, updates, and deletes students
- Computes batch-level analytics
- Prevents duplicate roll numbers in the batch

### `Student.java`
- Represents a student record
- Stores `rollNumber`, `name`, `marks[]`, `total`, `average`, `grade`, and `isPass`
- Computes total, average, grade, and pass/fail result
- Prints student details

## OOP Concepts Used

- Object-oriented design with separate classes for campus, batch, and student
- Encapsulation concept is present in logical design, but fields are package-private and can be improved by using private fields with access methods
- Abstraction through classes representing real-world entities
- Composition: `Campus` contains batches, `Batch` contains students
- No inheritance or interfaces are used currently
- No polymorphism is implemented yet

## Program Flow

1. Program starts from `Main.main()`.
2. The campus object is created.
3. The menu is displayed repeatedly until the user selects Exit.
4. Based on user choice, the program:
   - Adds batches
   - Displays batches
   - Adds students to a batch
   - Displays students of a batch
   - Searches, updates, or deletes student records
   - Calculates batch or campus analytics
5. Input validation prevents duplicate batches and duplicate student roll numbers.
6. The loop stops when the user enters `10`.

## Menu System Explanation

The menu in `Main.java` provides the following options:

- `1. Add Batch` — Adds a new batch by name
- `2. Display Batches` — Shows all stored batches
- `3. Add Student To Batch` — Adds a student under a chosen batch
- `4. Display Students Of Batch` — Displays student details for one batch
- `5. Search Student` — Finds a student by roll number inside a chosen batch
- `6. Update Student` — Modifies a student's name and marks
- `7. Delete Student` — Removes a student from a batch
- `8. Batch Analytics` — Computes topper, batch average, pass/fail counts
- `9. Campus Analytics` — Computes overall topper, best batch, total students
- `10. Exit` — Closes the application

The menu loop uses a `do...while` structure to continue until the exit choice is selected.

## File Handling / Database Explanation

- This project currently does not use file handling or persistent storage.
- All data is stored in memory using arrays while the application runs.
- When the program exits, all batches and student records are lost.
- Recommended future improvement: add file persistence (`CSV`, `JSON`, or text files) or connect to a database.

## Exception Handling

- The project currently does not use Java `try/catch` exception handling.
- It relies on input validation and `null` checks to prevent invalid operations.
- Potential runtime issue: `Scanner.nextInt()` can throw `InputMismatchException` if the user enters non-numeric data.
- Recommended improvement: wrap input operations in exception handling and sanitize user input.

## Improvement Suggestions

1. Use `private` fields and add getters/setters to enforce encapsulation.
2. Replace fixed-size arrays with `ArrayList<Batch>` and `ArrayList<Student>` for dynamic storage.
3. Add `try/catch` blocks around input parsing to handle invalid numeric input.
4. Separate the user interface from business logic into controller/service classes.
5. Add package structure such as `src/model`, `src/service`, and `src/ui`.
6. Implement persistence with file handling or a simple database.
7. Introduce inheritance/interfaces for future entities like `Person`, `Teacher`, or `Administration`.
8. Add unit tests for business logic and analytics.
9. Use Java naming conventions and constants for repeated text values.
10. Add comments and JavaDoc for every method.

## Learning Outcomes

- Understood how to design Java classes for real-world entities
- Gained practice with arrays, loops, and conditionals
- Learned how to build a console menu-driven program
- Learned how to perform calculations and aggregate analytics
- Practiced basic validation and runtime user interaction
- Identified opportunities for stronger OOP and persistence

## Author

- Developed by: `Your Name`
- Project type: Academic case study / semester project
- Recommended for: GitHub portfolio, resume project, Java practice

---

## Detailed File Purpose

### `Main.java`
- Drives the application
- Builds the interactive menu
- Reads user commands
- Delegates operations to `Campus` and `Batch`

### `Campus.java`
- Maintains a list of batches
- Adds new batches with duplicate checking
- Displays all batches
- Searches for a batch
- Performs campus-wide analytics

### `Batch.java`
- Maintains a list of students for one batch
- Adds students with roll number validation
- Displays all students
- Locates a student by roll number
- Updates student marks and recalculates results
- Deletes student records by shifting the array
- Computes batch analytics

### `Student.java`
- Stores student identity and grading data
- Computes total marks, average, grade, and pass/fail status
- Displays complete student result information

## Detected Java Elements

- Classes: `Main`, `Campus`, `Batch`, `Student`
- Constructors: `Student(int, String, int[])`, `Batch(String)`
- Methods: multiple methods across all classes for menu handling, validation, CRUD operations, and analytics
- Arrays: `Batch[] batches`, `Student[] students`, `int[] marks`
- Collections: none used
- Inheritance: not used
- Polymorphism: not used
- Interfaces: not used
- Exception handling: absent, recommended for input validation
- File handling: absent

## ASCII Diagrams

### Class Diagram

```
+-----------------+        +-----------------+        +-----------------+
|      Campus     |        |      Batch      |        |     Student     |
+-----------------+        +-----------------+        +-----------------+
| - Batch[] batches|        | - String batchName|      | - int rollNumber|
| - int batchCount|        | - Student[] students|   | - String name   |
+-----------------+        | - int studentCount|     | - int[] marks   |
| + addBatch()    |        +-----------------+        | - int total     |
| + displayBatches()|      | + addStudent()    |     | - double average|
| + searchBatch() |        | + displayStudents()|    | - char grade    |
| + campusAnalytics()|     | + searchStudent() |     | - boolean isPass|
+-----------------+        | + updateStudent() |     +-----------------+
                           | + deleteStudent() |     | + calculateTotal()|
                           | + batchAnalytics()|     | + calculateAverage()|
                           +-----------------+     | + calculateGrade()|
                                                      | + calculateResult()|
                                                      | + displayStudent()|
                                                      +-----------------+
```

### Flowchart

```
[Start] -> [Create Campus] -> [Show Menu]
    |-- 1: Add Batch ------------------> [Add Batch] -> [Back to Menu]
    |-- 2: Display Batches -----------> [Display Batches] -> [Back to Menu]
    |-- 3: Add Student ---------------> [Find Batch] -> [Add Student] -> [Back]
    |-- 4: Display Students ----------> [Find Batch] -> [Display Students] -> [Back]
    |-- 5: Search Student ------------> [Find Batch] -> [Search Student] -> [Show Result]
    |-- 6: Update Student ------------> [Find Batch] -> [Update Student] -> [Back]
    |-- 7: Delete Student ------------> [Find Batch] -> [Delete Student] -> [Back]
    |-- 8: Batch Analytics -----------> [Find Batch] -> [Batch Analytics] -> [Back]
    |-- 9: Campus Analytics ----------> [Campus Analytics] -> [Back]
    |-- 10: Exit ---------------------> [Exit]
```

### Module Diagram

```
[Main] -> [Campus] -> [Batch] -> [Student]

Main: menu control and user input
Campus: campus management and analytics
Batch: batch student management
Student: grade computations and display
```

### Project Architecture Diagram

```
+------------------------+
|    User Console UI     |
+------------------------+
            |
            v
+------------------------+
|        Main.java       |
|  (Menu and Input Flow) |
+------------------------+
            |
            v
+------------------------+
|      Campus.java       |
|  (Batch container and  |
|   campus analytics)    |
+------------------------+
            |
            v
+------------------------+
|       Batch.java       |
|  (Student operations   |
|   and batch analytics) |
+------------------------+
            |
            v
+------------------------+
|      Student.java      |
|  (Record and grading)  |
+------------------------+
```

## Notes for Semester Submission

- This README is designed to explain the project clearly for evaluators.
- The code structure is simple and shows a working console-based campus system.
- For higher grades, add persistence, stronger encapsulation, and a package-based structure.

## Suggested Next Steps

- Move the Java files into `src/`
- Add a `database/` folder for persistence files
- Add a `docs/` folder for architecture diagrams and requirements
- Use `ArrayList` and exception handling
- Add a `Person` superclass or interfaces for cleaner design
- Consider implementing a GUI later with JavaFX or Swing
