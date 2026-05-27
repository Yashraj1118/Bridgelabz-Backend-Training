package com.example.taskflow.exception;

public class TaskAssignmentException
        extends TaskManagementException {
    public TaskAssignmentException(String msg) {
        super("TASK_003", "Assignment failed: " + msg, msg);
    }
}