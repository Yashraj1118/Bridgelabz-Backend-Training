package com.example.taskflow.entity;

import jakarta.persistence.*;
import com.example.taskflow.enums.Severity;
import lombok.*;

@Setter
@Getter
@Entity
@DiscriminatorValue("BUG")
public class BugTask extends Task {

    @Enumerated(EnumType.STRING)
    private Severity severity;

    @Column(columnDefinition = "TEXT")
    private String stepsToReproduce;

    private String environment;

    @PrePersist
    @PreUpdate
    public void validate() {
        if (severity == Severity.CRITICAL && (stepsToReproduce == null || stepsToReproduce.isBlank())) {
            throw new IllegalArgumentException("Critical bugs MUST have steps to reproduce");
        }
    }


    @Override
    public double calculatePriorityScore() {
        double basePriority = getPriority() != null ? getPriority().ordinal() + 1 : 1;
        double multiplier = switch (severity) {
            case CRITICAL -> 3;
            case HIGH -> 2;
            case MEDIUM -> 1;
            case LOW -> 0.5;
        };
        return basePriority * multiplier;

    }

    @Override
    public double estimateCompletionTime() {
        if (severity == null) return 2.0;
        return switch(severity){
            case LOW -> 1;
            case MEDIUM -> 2;
            case HIGH -> 4;
            case CRITICAL -> 8;
        };
    }

}