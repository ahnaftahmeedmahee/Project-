# UML Class Diagram

```mermaid
classDiagram
    Main --> Dashboard
    Dashboard --> StudentManager
    Dashboard --> AttendanceManager
    Dashboard --> InputValidator
    Dashboard --> ReportGenerator
    StudentManager --> FileHandler
    StudentManager --> Student
    AttendanceManager --> FileHandler
    AttendanceManager --> Attendance
    ReportGenerator --> AttendanceCalculator
```
