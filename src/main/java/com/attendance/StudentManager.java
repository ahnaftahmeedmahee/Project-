package com.attendance;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Adds, finds and stores students.
public class StudentManager {
    private List<Student> students;
    private FileHandler fileHandler;

    public StudentManager(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.students = new ArrayList<>(fileHandler.loadStudents());
    }

    public boolean addStudent(String id, String name) throws IOException {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) return false;
        }
        students.add(new Student(id.trim(), name.trim()));
        fileHandler.saveStudents(students);
        return true;
    }

    public List<Student> getStudents() {
        return students;
    }

    public Student findStudent(String id) {
        for (Student student : students) {
            if (student.getId().equalsIgnoreCase(id)) return student;
        }
        return null;
    }
}
