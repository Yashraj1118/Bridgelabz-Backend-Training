package com.example.taskflow.exception;

public class ValidationException
        extends TaskManagementException {
    public ValidationException(String msg) {
        super("VAL_001", "Validation failed: " + msg, msg);
    }
}