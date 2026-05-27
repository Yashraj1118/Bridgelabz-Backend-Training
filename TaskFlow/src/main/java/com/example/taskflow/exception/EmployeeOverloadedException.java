package com.example.taskflow.exception;

public class EmployeeOverloadedException
        extends TaskManagementException {
    public EmployeeOverloadedException(String name) {
        super("EMP_002",
                "Employee overloaded: " + name,
                "Exceeds capacity");
    }
}