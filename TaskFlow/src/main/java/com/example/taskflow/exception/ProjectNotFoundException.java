package com.example.taskflow.exception;

public class ProjectNotFoundException
        extends TaskManagementException {
    public ProjectNotFoundException(Long id) {
        super("PROJ_001",
                "Project not found: " + id,
                "ID: " + id);
    }
}