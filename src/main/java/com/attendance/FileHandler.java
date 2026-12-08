package com.attendance;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// Reads and writes the two text files used by the application.
public class FileHandler {
    private static final String STUDENT_FILE = "students.txt";
    private static final String ATTENDANCE_FILE = "attendance.txt";

    public List<Student> loadStudents() {
        List<Student> students = new ArrayList<>();
        File file = new File(STUDENT_FILE);
        if (!file.exists()) return students;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length == 2) students.add(new Student(parts[0], parts[1]));
            }
        } catch (IOException e) {
            System.out.println("Could not load students: " + e.getMessage());
        }
        return students;
    }

    public List<Attendance> loadAttendance() {
        List<Attendance> records = new ArrayList<>();
        File file = new File(ATTENDANCE_FILE);
        if (!file.exists()) return records;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 3);
                if (parts.length == 3) {
                    records.add(new Attendance(parts[0], parts[1], parts[2]));
                }
            }
        } catch (IOException e) {
            System.out.println("Could not load attendance: " + e.getMessage());
        }
        return records;
    }

    public void saveStudents(List<Student> students) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(STUDENT_FILE))) {
            for (Student student : students) {
                writer.println(student.getId() + "," + student.getName());
            }
        }
    }

    public void saveAttendance(List<Attendance> records) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ATTENDANCE_FILE))) {
            for (Attendance record : records) {
                writer.println(record.getStudentId() + "," + record.getDate()
                        + "," + record.getStatus());
            }
        }
    }
}
