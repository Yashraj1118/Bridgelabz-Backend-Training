package com.example.taskflow.exception;

public class ProjectCompletedException
        extends TaskManagementException {
    public ProjectCompletedException(Long id) {
        super("PROJ_002",
                "Cannot modify completed project: " + id,
                "Project is completed");
    }
}