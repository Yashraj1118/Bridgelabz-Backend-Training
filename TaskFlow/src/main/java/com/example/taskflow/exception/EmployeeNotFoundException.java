package com.example.taskflow.exception;

public class EmployeeNotFoundException
        extends TaskManagementException {
    public EmployeeNotFoundException(Long id) {
        super("EMP_001",
                "Employee not found: " + id,
                "ID: " + id);
    }
}