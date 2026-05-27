package com.example.taskflow.exception;

public class TaskAlreadyCompletedException
        extends TaskManagementException {
    public TaskAlreadyCompletedException(Long id) {
        super("TASK_002",
                "Task already completed: " + id,
                "Cannot modify completed task");
    }
}