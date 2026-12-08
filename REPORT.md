# Student Attendance Management System — Project Report

## 1. Project scenario
This project is a small attendance system for a teacher. The teacher can add students, mark each selected student as Present or Absent, view attendance records, and see a student's attendance percentage.

## 2. Objectives
- Store student details.
- Record daily attendance.
- Save information in text files so it remains after closing the program.
- Provide a simple JavaFX graphical user interface.

## 3. UML diagram
See `UML.md` in the project folder. The diagram shows how Main starts Dashboard, and how Dashboard uses the manager and helper classes.

## 4. Classes and design choices
The project contains ten classes:
1. **Main:** starts the JavaFX application.
2. **Student:** data class containing a student's ID and name.
3. **Attendance:** data class containing student ID, date, and attendance status.
4. **StudentManager:** adds students, checks duplicate IDs, and finds students.
5. **AttendanceManager:** creates and stores attendance records.
6. **FileHandler:** reads and writes the student and attendance text files.
7. **InputValidator:** checks that the ID and name are not empty and do not contain commas.
8. **AttendanceCalculator:** calculates the percentage of records marked Present.
9. **ReportGenerator:** creates a short attendance report for one student.
10. **Dashboard:** displays the JavaFX interface and responds to button clicks.

Only Student and Attendance are data classes. The other eight classes contain application logic, so the project meets the requirement for at least seven non-data classes.

The classes have separate responsibilities. For example, file operations are kept in FileHandler instead of being repeated in the user interface. This makes the program easier to understand and maintain.

## 5. Implementation
The project is written in Java and uses JavaFX controls such as TextField, Button, Label, TableView, and Alert. ArrayList is used to keep students and attendance records while the program is running.

The teacher enters a student's ID and name and clicks Add Student. The system validates the input and checks for a duplicate ID. The teacher then selects a student and clicks Mark Present or Mark Absent. The system records the current date and selected status. View Report calculates and displays the percentage of attendance marked Present.

## 6. File handling and exception handling
The program uses two comma-separated text files:
- `students.txt` stores student IDs and names.
- `attendance.txt` stores student IDs, dates, and attendance statuses.

FileHandler uses FileReader and BufferedReader to load information and FileWriter and PrintWriter to save information. Try-with-resources closes file streams automatically. IOException is caught when loading files and handled in the JavaFX interface when saving fails. If the files do not exist on the first run, the program starts with empty lists and creates the files when data is saved.

## 7. How to run
The project uses Maven to manage JavaFX. Install JDK 17 or newer and Maven, open the project as a Maven project in an IDE, and run `mvn clean javafx:run`.

## 8. Conclusion
The Student Attendance Management System demonstrates object-oriented class design, a JavaFX graphical interface, text-file storage, input validation, and exception handling in a small and understandable project.
