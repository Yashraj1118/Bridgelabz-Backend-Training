package com.example.taskflow.controller;

import com.example.taskflow.dto.ProjectDTO;
import com.example.taskflow.entity.Project;
import com.example.taskflow.entity.Task;
import com.example.taskflow.service.ProjectService;
import com.example.taskflow.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private TaskService taskService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Project> create(
            @Valid @RequestBody ProjectDTO dto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(projectService.createProject(dto));
    }

    @GetMapping
    public ResponseEntity<List<Project>> getAll() {
        return ResponseEntity.ok(
                projectService.getAllProjects());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Project> getById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                projectService.getById(id));
    }

    @GetMapping("/{id}/progress")
    public ResponseEntity<Double> getProgress(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                projectService.getProgress(id));
    }

    @GetMapping("/{id}/tasks")
    public ResponseEntity<List<Task>> getTasks(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                taskService.getTasksByProject(id));
    }

    @PostMapping("/{projectId}/tasks/{taskId}")
    public ResponseEntity<Project> addTask(
            @PathVariable Long projectId,
            @PathVariable Long taskId) {
        return ResponseEntity.ok(
                projectService.addTask(projectId, taskId));
    }

    @PostMapping("/{projectId}/employees/{empId}")
    public ResponseEntity<Project> addEmployee(
            @PathVariable Long projectId,
            @PathVariable Long empId) {
        return ResponseEntity.ok(
                projectService.addEmployee(projectId, empId));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Project> update(
            @PathVariable Long id,
            @RequestBody ProjectDTO dto) {
        return ResponseEntity.ok(
                projectService.updateProject(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {
        projectService.deleteProject(id);
        return ResponseEntity.noContent().build();
    }
}