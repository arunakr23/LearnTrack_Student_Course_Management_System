package com.airtribe.learntrack.util;

public class InputValidator extends Exception {

    public static boolean isValidId(int id) {
        return id > 0;
    }

    public static boolean isValidString(String value) {
        return value != null && !value.trim().isEmpty();
    }
    
}
