package com.example.taskflow.strategy;

import com.example.taskflow.entity.Task;

public interface PriorityStrategy {
    double calculatePriority(Task task);
}