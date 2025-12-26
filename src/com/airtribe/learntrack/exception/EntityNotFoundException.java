package com.airtribe.learntrack.exception;

public class EntityNotFoundException extends Exception {
 
    // Constructor with custom message
    public EntityNotFoundException(String message) {
        super(message);
    }

    // Optional default constructor
    public EntityNotFoundException() {
        super("Entity not found.");
    }   
}
