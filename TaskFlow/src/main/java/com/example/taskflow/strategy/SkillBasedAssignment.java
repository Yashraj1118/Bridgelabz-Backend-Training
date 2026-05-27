package com.example.taskflow.strategy;

import com.example.taskflow.entity.Employee;
import com.example.taskflow.entity.Task;
import org.springframework.stereotype.Component;
import java.util.List;

@Component("skillBased")
public class SkillBasedAssignment
        implements AssignmentStrategy {

    @Override
    public Employee assignTask(Task task,
                               List<Employee> employees) {
        return employees.stream()
                .filter(e -> e.getSkills() != null
                        && !e.getSkills().isEmpty())
                .findFirst()
                .orElse(employees.isEmpty()
                        ? null : employees.get(0));
    }
}