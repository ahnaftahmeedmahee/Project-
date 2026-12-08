package com.attendance;

import java.util.List;

// Creates a plain-text summary for the selected student.
public class ReportGenerator {
    private AttendanceCalculator calculator;

    public ReportGenerator(AttendanceCalculator calculator) {
        this.calculator = calculator;
    }

    public String createStudentReport(Student student, List<Attendance> records) {
        double percentage = calculator.calculatePercentage(student.getId(), records);
        return "Attendance report for " + student.getName()
                + "\nStudent ID: " + student.getId()
                + "\nAttendance: " + String.format("%.1f", percentage) + "%";
    }
}
