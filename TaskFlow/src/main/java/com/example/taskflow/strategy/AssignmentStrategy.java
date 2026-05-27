package com.example.taskflow.strategy;

import com.example.taskflow.entity.Employee;
import com.example.taskflow.entity.Task;
import java.util.List;

public interface AssignmentStrategy {
    Employee assignTask(Task task,
                        List<Employee> availableEmployees);
}