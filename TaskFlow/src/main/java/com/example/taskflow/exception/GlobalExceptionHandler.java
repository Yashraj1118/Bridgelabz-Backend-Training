package com.example.taskflow.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.security.access.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Error Response Builder
    private Map<String, Object> buildError(
            String code, String message,
            String details, int status) {
        Map<String, Object> err = new HashMap<>();
        err.put("code", code);
        err.put("message", message);
        err.put("timestamp", LocalDateTime.now().toString());
        err.put("details", details);
        return err;
    }

    @ExceptionHandler(TaskNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleTaskNotFound(
            TaskNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildError("TASK_NOT_FOUND",
                        ex.getMessage(), ex.getDetails(), 404));
    }

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleEmpNotFound(
            EmployeeNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildError("EMPLOYEE_NOT_FOUND",
                        ex.getMessage(), ex.getDetails(), 404));
    }

    @ExceptionHandler(ProjectNotFoundException.class)
    public ResponseEntity<Map<String, Object>> handleProjNotFound(
            ProjectNotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(buildError("PROJECT_NOT_FOUND",
                        ex.getMessage(), ex.getDetails(), 404));
    }

    @ExceptionHandler(TaskAlreadyCompletedException.class)
    public ResponseEntity<Map<String, Object>> handleCompleted(
            TaskAlreadyCompletedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildError("TASK_COMPLETED",
                        ex.getMessage(), ex.getDetails(), 400));
    }

    @ExceptionHandler(InvalidTaskStatusTransitionException.class)
    public ResponseEntity<Map<String, Object>> handleTransition(
            InvalidTaskStatusTransitionException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildError("INVALID_STATUS_TRANSITION",
                        ex.getMessage(), ex.getDetails(), 400));
    }

    @ExceptionHandler(EmployeeOverloadedException.class)
    public ResponseEntity<Map<String, Object>> handleOverloaded(
            EmployeeOverloadedException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildError("EMPLOYEE_OVERLOADED",
                        ex.getMessage(), ex.getDetails(), 400));
    }

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(
            ValidationException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildError("VALIDATION_ERROR",
                        ex.getMessage(), ex.getDetails(), 400));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>>
    handleMethodValidation(
            MethodArgumentNotValidException ex) {
        StringBuilder details = new StringBuilder();
        ex.getBindingResult().getAllErrors().forEach(e -> {
            String field = ((FieldError) e).getField();
            details.append(field)
                    .append(": ")
                    .append(e.getDefaultMessage())
                    .append("; ");
        });
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(buildError("VALIDATION_ERROR",
                        "Validation failed",
                        details.toString(), 400));
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<Map<String, Object>> handleAccessDenied(
            AccessDeniedException ex) {
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(buildError("ACCESS_DENIED",
                        "Access denied", ex.getMessage(), 403));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGeneral(
            Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(buildError("INTERNAL_ERROR",
                        "An unexpected error occurred",
                        ex.getMessage(), 500));
    }
}