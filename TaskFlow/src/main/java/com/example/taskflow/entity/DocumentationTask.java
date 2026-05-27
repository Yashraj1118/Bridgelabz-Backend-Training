package com.example.taskflow.entity;

import jakarta.persistence.*;
import com.example.taskflow.enums.DocumentType;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@DiscriminatorValue("DOC")
public class DocumentationTask extends Task {


    @Enumerated(EnumType.STRING)
    private DocumentType documentType;

    private Integer pageCount;
    private boolean requiresReview;

    @PrePersist
    @PreUpdate
    public void validate() {
        if (pageCount == null || pageCount <= 0) {
            throw new IllegalArgumentException("Page count must be positive");
        }
    }

    @Override
    public double calculatePriorityScore() {
        double basePriority = getPriority() != null
                ? getPriority().ordinal() + 1 : 1;
        double urgencyBonus = getDaysRemaining() < 3 ? 2.0 : 0.0;
        return basePriority + urgencyBonus;
    }

    @Override
    public double estimateCompletionTime() {
        double base = pageCount != null
                ? pageCount * 0.5 : 0.5;
        double reviewTime = requiresReview ? 2.0 : 0.0;
        return base + reviewTime;
    }

}