package com.example.taskflow.controller;

import com.example.taskflow.dto.TaskRequestDTO;
import com.example.taskflow.entity.Task;
import com.example.taskflow.enums.TaskStatus;
import com.example.taskflow.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping
    public ResponseEntity<Task> createTask(
            @Valid @RequestBody TaskRequestDTO dto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(taskService.createTask(dto));
    }

    @GetMapping
    public ResponseEntity<Page<Task>> getAllTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) TaskStatus status,
            @RequestParam(required = false) Long employeeId,
            @RequestParam(required = false) Long projectId) {

        if (status != null) {
            return ResponseEntity.ok(
                    taskService.getTasksByStatus(status)
                            .stream()
                            .collect(java.util.stream.Collectors
                                    .collectingAndThen(
                                            java.util.stream.Collectors
                                                    .toList(),
                                            PageImpl::new)));
        }

        return ResponseEntity.ok(
                taskService.getAllTasks(
                        PageRequest.of(page, size)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                taskService.getTaskById(id));
    }

    @GetMapping("/overdue")
    public ResponseEntity<List<Task>> getOverdue() {
        return ResponseEntity.ok(
                taskService.getOverdueTasks());
    }

    @GetMapping("/due-within")
    public ResponseEntity<List<Task>> getDueWithin(
            @RequestParam int days) {
        return ResponseEntity.ok(
                taskService.getTasksDueWithin(days));
    }

    @GetMapping("/statistics")
    public ResponseEntity<Map<TaskStatus, Long>> getStats() {
        return ResponseEntity.ok(
                taskService.getStatistics());
    }

    @PostMapping("/{taskId}/assign/{employeeId}")
    public ResponseEntity<Task> assignTask(
            @PathVariable Long taskId,
            @PathVariable Long employeeId) {
        return ResponseEntity.ok(
                taskService.assignTask(taskId, employeeId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequestDTO dto) {
        return ResponseEntity.ok(
                taskService.updateTask(id, dto));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Task> updateStatus(
            @PathVariable Long id,
            @RequestParam TaskStatus newStatus) {
        return ResponseEntity.ok(
                taskService.updateStatus(id, newStatus));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteTask(
            @PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}