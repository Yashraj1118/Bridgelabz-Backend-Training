package com.example.taskflow.service;

import com.example.taskflow.dto.TaskRequestDTO;
import com.example.taskflow.entity.*;
import com.example.taskflow.enums.TaskStatus;
import com.example.taskflow.exception.*;
import com.example.taskflow.repository.*;
import com.example.taskflow.strategy.AssignmentStrategy;
import com.example.taskflow.strategy.PriorityStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final PriorityStrategy priorityStrategy;
    private final AssignmentStrategy assignmentStrategy;

    @Autowired
    public TaskService(
            TaskRepository taskRepository,
            EmployeeRepository employeeRepository,
            ProjectRepository projectRepository,
            @Qualifier("fifo")
            PriorityStrategy priorityStrategy,
            @Qualifier("workloadBased")
            AssignmentStrategy assignmentStrategy) {
        this.taskRepository = taskRepository;
        this.employeeRepository = employeeRepository;
        this.projectRepository = projectRepository;
        this.priorityStrategy = priorityStrategy;
        this.assignmentStrategy = assignmentStrategy;
    }

    public Task createTask(TaskRequestDTO dto) {
        Task task;
        String type = dto.getTaskType();

        if ("BUG".equalsIgnoreCase(type)) {
            task = new BugTask();
        } else if ("FEATURE".equalsIgnoreCase(type)) {
            task = new FeatureTask();
        } else {
            task = new DocumentationTask();
            ((DocumentationTask) task).setPageCount(1);
        }

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(dto.getPriority());
        task.setDueDate(dto.getDueDate());

//        if (dto.getProjectId() != null) {
//            Project project = projectRepository
//                    .findById(dto.getProjectId())
//                    .orElseThrow(() ->
//                            new ProjectNotFoundException(
//                                    dto.getProjectId()));
//            task.setProject(project);
//        }

        if (dto.getEmployeeId() != null) {
            Employee emp = employeeRepository
                    .findById(dto.getEmployeeId())
                    .orElseThrow(() ->
                            new EmployeeNotFoundException(
                                    dto.getEmployeeId()));
            task.setAssignedEmployee(emp);
        }

        return taskRepository.save(task);
    }

    @Transactional(readOnly = true)
    public Page<Task> getAllTasks(Pageable pageable) {
        return taskRepository.findAll(pageable);
    }

    // GET BY ID
    @Transactional(readOnly = true)
    public Task getTaskById(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }

    // UPDATE TASK
    public Task updateTask(Long id, TaskRequestDTO dto) {
        Task task = getTaskById(id);

        if (task.getStatus() == TaskStatus.COMPLETED) {
            throw new TaskAlreadyCompletedException(id);
        }

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(dto.getPriority());
        task.setDueDate(dto.getDueDate());

        return taskRepository.save(task);
    }

    // UPDATE STATUS
    public Task updateStatus(Long id, TaskStatus newStatus) {
        Task task = getTaskById(id);
        TaskStatus currentStatus = task.getStatus();

        if (currentStatus == TaskStatus.COMPLETED
                || currentStatus == TaskStatus.CANCELLED) {
            throw new TaskAlreadyCompletedException(id);
        }

        task.setStatus(newStatus);
        return taskRepository.save(task);
    }

    // DELETE TASK
    public void deleteTask(Long id) {
        Task task = getTaskById(id);
        taskRepository.delete(task);
    }

    // ASSIGN TASK
    public Task assignTask(Long taskId, Long empId) {
        Task task = getTaskById(taskId);
        Employee emp = employeeRepository
                .findById(empId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(empId));

        task.setAssignedEmployee(emp);
        return taskRepository.save(task);
    }

    // GET OVERDUE
    @Transactional(readOnly = true)
    public List<Task> getOverdueTasks() {
        List<TaskStatus> done = Arrays.asList(
                TaskStatus.COMPLETED, TaskStatus.CANCELLED);
        return taskRepository.findOverdueTasks(
                LocalDateTime.now(), done);
    }

    // FILTER BY STATUS
    @Transactional(readOnly = true)
    public List<Task> getTasksByStatus(TaskStatus status) {
        return taskRepository.findByStatus(status);
    }

    // FILTER BY EMPLOYEE
    @Transactional(readOnly = true)
    public List<Task> getTasksByEmployee(Long empId) {
        return taskRepository.findByAssignedEmployeeId(empId);
    }

    // FILTER BY PROJECT
    @Transactional(readOnly = true)
    public List<Task> getTasksByProject(Long projectId) {
        return taskRepository.findByProjectId(projectId);
    }

    // DUE WITHIN DAYS
    @Transactional(readOnly = true)
    public List<Task> getTasksDueWithin(int days) {
        LocalDateTime future =
                LocalDateTime.now().plusDays(days);
        return taskRepository.findByDueDateBefore(future);
    }

    // STATISTICS
    @Transactional(readOnly = true)
    public Map<TaskStatus, Long> getStatistics() {
        return taskRepository.findAll().stream()
                .collect(Collectors.groupingBy(
                        Task::getStatus,
                        Collectors.counting()));
    }

    // ASYNC NOTIFICATION
    @Async
    public CompletableFuture<Void>
    sendTaskAssignmentNotificationAsync(
            Long taskId, Long empId) {
        System.out.println("Async notification for task: "
                + taskId + " emp: " + empId);
        return CompletableFuture.completedFuture(null);
    }
}