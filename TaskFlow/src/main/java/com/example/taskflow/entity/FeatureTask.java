package com.example.taskflow.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Setter
@Getter
@Entity
@DiscriminatorValue("FEATURE")
public class FeatureTask extends Task {


    @Column(columnDefinition = "TEXT")
    private String userStory;

    @ElementCollection
    @CollectionTable(
            name = "acceptance_criteria",
            joinColumns = @JoinColumn(name = "task_id")
    )
    @Column(name = "criterion")
    private List<String> acceptanceCriteria = new ArrayList<>();

    private Integer storyPoints;

    @PrePersist
    @PreUpdate
    public void validate() {
        if (acceptanceCriteria == null || acceptanceCriteria.isEmpty()) {
            throw new IllegalArgumentException("Feature tasks must have at least one " + "acceptance criterion");
        }
    }

    @Override
    public double calculatePriorityScore() {
        double basePriority = getPriority() != null
                ? getPriority().ordinal() + 1 : 1;
        double points = storyPoints != null
                ? storyPoints : 1;
        return basePriority * points;
    }

    @Override
    public double estimateCompletionTime() {
        return storyPoints != null ? storyPoints * 2.0 : 2.0;
    }

}