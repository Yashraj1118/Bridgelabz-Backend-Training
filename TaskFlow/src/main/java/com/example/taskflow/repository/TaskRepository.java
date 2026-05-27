package com.example.taskflow.repository;

import com.example.taskflow.entity.Task;
import com.example.taskflow.enums.TaskStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TaskRepository
        extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByAssignedEmployeeId(Long employeeId);

    List<Task> findByProjectId(Long projectId);

    List<Task> findByDueDateBefore(LocalDateTime date);

    Page<Task> findByProjectId(
            Long projectId, Pageable pageable);

    @Query("SELECT t FROM Task t WHERE " +
            "t.dueDate < :date AND " +
            "t.status NOT IN :statuses")
    List<Task> findOverdueTasks(
            @Param("date") LocalDateTime date,
            @Param("statuses") List<TaskStatus> statuses);

    @Query("SELECT t FROM Task t " +
            "JOIN FETCH t.assignedEmployee " +
            "WHERE t.project.id = :projectId")
    List<Task> findTasksWithEmployee(
            @Param("projectId") Long projectId);

    @Query("SELECT COUNT(t) FROM Task t WHERE " +
            "t.assignedEmployee.id = :empId AND " +
            "t.status NOT IN :statuses")
    Long countActiveTasksForEmployee(
            @Param("empId") Long empId,
            @Param("statuses") List<TaskStatus> statuses);

    @Query(value =
            "SELECT task_type, COUNT(*) " +
                    "FROM tasks GROUP BY task_type",
            nativeQuery = true)
    List<Object[]> countByTaskType();
}