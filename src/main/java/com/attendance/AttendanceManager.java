package com.attendance;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Marks attendance and keeps the attendance records.
public class AttendanceManager {
    private List<Attendance> records;
    private FileHandler fileHandler;

    public AttendanceManager(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.records = new ArrayList<>(fileHandler.loadAttendance());
    }

    public void markAttendance(String studentId, String status) throws IOException {
        records.add(new Attendance(studentId, LocalDate.now().toString(), status));
        fileHandler.saveAttendance(records);
    }

    public List<Attendance> getRecords() {
        return records;
    }
}
