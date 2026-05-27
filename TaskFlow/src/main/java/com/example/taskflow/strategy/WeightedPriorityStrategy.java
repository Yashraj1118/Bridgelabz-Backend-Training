package com.example.taskflow.strategy;

import com.example.taskflow.entity.Task;
import org.springframework.stereotype.Component;

@Component("weighted")
public class WeightedPriorityStrategy
        implements PriorityStrategy {

    @Override
    public double calculatePriority(Task task) {
        double priority = task.getPriority() != null
                ? task.getPriority().ordinal() + 1 : 1;
        double deadlineProximity = task.getDaysRemaining() > 0
                ? 1.0 / task.getDaysRemaining() : 10.0;
        return priority * deadlineProximity;
    }
}