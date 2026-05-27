package com.example.taskflow.strategy;

import com.example.taskflow.entity.Task;
import org.springframework.stereotype.Component;

@Component("businessValue")
public class BusinessValuePriorityStrategy
        implements PriorityStrategy {

    @Override
    public double calculatePriority(Task task) {
        double priority = task.getPriority() != null
                ? task.getPriority().ordinal() + 1 : 1;
        double projectImportance = 2.0;
        double clientImpact = 1.5;
        return priority * projectImportance * clientImpact;
    }
}