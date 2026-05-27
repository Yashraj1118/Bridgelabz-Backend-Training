package com.example.taskflow.exception;

public class TaskNotFoundException
        extends TaskManagementException {
    public TaskNotFoundException(Long id) {
        super("TASK_001",
                "Task not found with id: " + id,
                "ID: " + id);
    }
}