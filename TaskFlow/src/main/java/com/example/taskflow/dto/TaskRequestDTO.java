package com.example.taskflow.dto;

import com.example.taskflow.enums.TaskPriority;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class TaskRequestDTO {


    @NotBlank(message = "Title is required")
    @Size(min = 5, max = 200,
            message = "Title must be 5-200 characters")
    private String title;

    private String description;

    @NotNull(message = "Priority is required")
    private TaskPriority priority;

    @NotNull(message = "Due date is required")
    @Future(message = "Due date must be in future")
    private LocalDateTime dueDate;

    private String taskType;
    private Long projectId;
    private Long employeeId;

}