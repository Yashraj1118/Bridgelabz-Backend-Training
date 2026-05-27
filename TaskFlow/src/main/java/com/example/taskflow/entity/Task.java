package com.example.taskflow.entity;

import jakarta.persistence.*;
import com.example.taskflow.enums.TaskPriority;
import com.example.taskflow.enums.TaskStatus;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@Getter
@Setter
@Entity
@Table(name = "tasks")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "task_type")
public abstract class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Enumerated(EnumType.STRING)
    private TaskPriority priority;

    @Enumerated(EnumType.STRING)
    private TaskStatus status = TaskStatus.TODO;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id")
    private Employee assignedEmployee;


    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime dueDate;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Version
    private Long version;

    // Abstract methods
    public abstract double calculatePriorityScore();

    public abstract double estimateCompletionTime();

    // Concrete methods
    public boolean isOverdue() {
        return dueDate != null
                && LocalDateTime.now().isAfter(dueDate)
                && status != TaskStatus.COMPLETED
                && status != TaskStatus.CANCELLED;
    }

    public long getDaysRemaining() {
        if (dueDate == null) return 0;
        return ChronoUnit.DAYS.between(
                LocalDateTime.now(), dueDate);
    }

    @Override
    public String toString() {
        return "Task{id=" + id +
                ", title='" + title + '\'' +
                ", priority=" + priority +
                ", status=" + status + '}';
    }
}

