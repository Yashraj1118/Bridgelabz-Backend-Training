package com.example.taskflow.strategy;

import com.example.taskflow.entity.Employee;
import com.example.taskflow.entity.Task;
import com.example.taskflow.repository.TaskRepository;
import com.example.taskflow.enums.TaskStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Component("workloadBased")
public class WorkLoadBasedAssignment
        implements AssignmentStrategy {

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public Employee assignTask(Task task,
                               List<Employee> employees) {
        List<TaskStatus> completedStatuses = Arrays.asList(
                TaskStatus.COMPLETED, TaskStatus.CANCELLED);

        return employees.stream()
                .min(Comparator.comparingLong(emp ->
                        taskRepository.countActiveTasksForEmployee(
                                emp.getId(), completedStatuses)))
                .orElseThrow(() ->
                        new RuntimeException("No employees available"));
    }
}