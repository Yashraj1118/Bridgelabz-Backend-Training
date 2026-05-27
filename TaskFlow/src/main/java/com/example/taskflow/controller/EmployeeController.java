package com.example.taskflow.controller;

import com.example.taskflow.dto.EmployeeDTO;
import com.example.taskflow.entity.Employee;
import com.example.taskflow.entity.Task;
import com.example.taskflow.service.EmployeeService;
import com.example.taskflow.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private TaskService taskService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Employee> create(
            @Valid @RequestBody EmployeeDTO dto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(employeeService.createEmployee(dto));
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<List<Employee>> getAll(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) String skill) {
        if (department != null) {
            return ResponseEntity.ok(
                    employeeService.getByDepartment(department));
        }
        if (skill != null) {
            return ResponseEntity.ok(
                    employeeService.getBySkill(skill));
        }
        return ResponseEntity.ok(
                employeeService.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                employeeService.getById(id));
    }

    @GetMapping("/{id}/tasks")
    public ResponseEntity<List<Task>> getTasks(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                taskService.getTasksByEmployee(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','MANAGER')")
    public ResponseEntity<Employee> update(
            @PathVariable Long id,
            @Valid @RequestBody EmployeeDTO dto) {
        return ResponseEntity.ok(
                employeeService.updateEmployee(id, dto));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {
        employeeService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}