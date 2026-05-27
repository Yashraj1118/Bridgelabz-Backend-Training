package com.example.taskflow.strategy;

import com.example.taskflow.entity.Employee;
import com.example.taskflow.entity.Task;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Component("roundRobin")
public class RoundRobinAssignment
        implements AssignmentStrategy {

    private final AtomicInteger counter =
            new AtomicInteger(0);

    @Override
    public Employee assignTask(Task task,
                               List<Employee> employees) {
        if (employees.isEmpty()) return null;
        int index = counter.getAndIncrement()
                % employees.size();
        return employees.get(index);
    }
}