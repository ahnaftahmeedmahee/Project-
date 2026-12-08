# Student Attendance Management System

A beginner-friendly JavaFX project. It stores students and attendance in two text files.

## Requirements
- JDK 17 or newer
- Maven
- Internet connection the first time Maven downloads JavaFX dependencies

## Run
1. Open this folder in IntelliJ IDEA (or another IDE) as a Maven project.
2. Wait for Maven to download dependencies.
3. Open the Maven panel and run `javafx:run` under Plugins > javafx.
   Or run this command in the project folder:

   `mvn clean javafx:run`

The application creates `students.txt` and `attendance.txt` in the folder from which it is run.

## How to use
1. Enter a student ID and name, then click Add Student.
2. Select the student in the Students table.
3. Click Mark Present or Mark Absent.
4. Select a student and click View Report to see their attendance percentage.

## The 10 classes
Main, Student, Attendance, StudentManager, AttendanceManager, FileHandler,
InputValidator, AttendanceCalculator, ReportGenerator, Dashboard.

Student and Attendance are data classes. The other eight classes perform actions or control the application.
