package com.example.taskflow.exception;

import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class TaskManagementException extends RuntimeException {

    private final String errorCode;
    private final LocalDateTime timestamp;
    private final String details;

    public TaskManagementException(
            String errorCode,
            String message,
            String details) {
        super(message);
        this.errorCode = errorCode;
        this.timestamp = LocalDateTime.now();
        this.details = details;
    }

    public TaskManagementException(
            String errorCode,
            String message,
            String details,
            Throwable cause) {
        super(message, cause);
        this.errorCode = errorCode;
        this.timestamp = LocalDateTime.now();
        this.details = details;
    }

}