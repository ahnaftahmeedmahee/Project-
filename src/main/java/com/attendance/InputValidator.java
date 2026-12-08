package com.attendance;


public class InputValidator {
    public boolean isValidStudent(String id, String name) {
        return id != null && !id.trim().isEmpty()
                && name != null && !name.trim().isEmpty()
                && !id.contains(",") && !name.contains(",");
    }
}
