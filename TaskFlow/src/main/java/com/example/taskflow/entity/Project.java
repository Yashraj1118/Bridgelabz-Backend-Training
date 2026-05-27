package com.example.taskflow.entity;

import jakarta.persistence.*;
import com.example.taskflow.enums.ProjectStatus;
import com.example.taskflow.enums.TaskStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status = ProjectStatus.PLANNING;

    @ManyToMany
    @JoinTable(
            name = "project_employees",
            joinColumns = @JoinColumn(name = "project_id"),
            inverseJoinColumns = @JoinColumn(name = "employee_id")
    )
    private Set<Employee> teamMembers = new HashSet<>();

    @OneToMany(
            mappedBy = "project",
            cascade = CascadeType.ALL
    )
    private List<Task> tasks = new ArrayList<>();

    public double calculateProgress() {
        if (tasks == null || tasks.isEmpty()) return 0.0;
        long completed = tasks.stream()
                .filter(t -> t.getStatus() == TaskStatus.COMPLETED)
                .count();
        return (double) completed / tasks.size() * 100;
    }

    public double getTotalEstimatedHours() {
        if (tasks == null) return 0.0;
        return tasks.stream()
                .mapToDouble(Task::estimateCompletionTime)
                .sum();
    }

    public boolean isActive() {
        return status == ProjectStatus.ACTIVE;
    }

}