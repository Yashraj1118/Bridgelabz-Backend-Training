package com.example.taskflow.repository;

import com.example.taskflow.entity.Project;
import com.example.taskflow.enums.ProjectStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ProjectRepository
        extends JpaRepository<Project, Long> {

    List<Project> findByStatus(ProjectStatus status);

    List<Project> findByEndDateBetween(
            LocalDateTime start, LocalDateTime end);
}
