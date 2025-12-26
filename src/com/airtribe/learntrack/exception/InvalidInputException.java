package com.airtribe.learntrack.exception;

public class InvalidInputException extends Exception{
    
    // Constructor with custom message
    public InvalidInputException(String message) {
        super(message);
    }

    // Optional default constructor
    public InvalidInputException() {
        super("Invalid input provided.");
    }
}
