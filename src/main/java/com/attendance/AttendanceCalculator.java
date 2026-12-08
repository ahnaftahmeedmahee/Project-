package com.attendance;

import java.util.List;

// Calculates the percentage of a student's recorded attendance marked Present.
public class AttendanceCalculator {
    public double calculatePercentage(String studentId, List<Attendance> records) {
        int total = 0;
        int present = 0;
        for (Attendance record : records) {
            if (record.getStudentId().equals(studentId)) {
                total++;
                if (record.getStatus().equals("Present")) present++;
            }
        }
        if (total == 0) return 0;
        return (present * 100.0) / total;
    }
}
