package com.example.taskflow.strategy;

import com.example.taskflow.entity.Task;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("fifo")
@Primary
public class FifoPriorityStrategy
        implements PriorityStrategy {

    @Override
    public double calculatePriority(Task task) {
        if (task.getCreatedAt() == null) return 0;
        return 1.0 / task.getCreatedAt()
                .toEpochSecond(
                        java.time.ZoneOffset.UTC);
    }
}