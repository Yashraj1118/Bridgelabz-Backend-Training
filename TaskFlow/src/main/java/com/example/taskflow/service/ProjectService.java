package com.example.taskflow.service;

import com.example.taskflow.dto.ProjectDTO;
import com.example.taskflow.entity.Employee;
import com.example.taskflow.entity.Project;
import com.example.taskflow.entity.Task;
import com.example.taskflow.enums.ProjectStatus;
import com.example.taskflow.exception.*;
import com.example.taskflow.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final EmployeeRepository employeeRepository;
    private final TaskRepository taskRepository;

    @Autowired
    public ProjectService(
            ProjectRepository projectRepository,
            EmployeeRepository employeeRepository,
            TaskRepository taskRepository) {
        this.projectRepository = projectRepository;
        this.employeeRepository = employeeRepository;
        this.taskRepository = taskRepository;
    }

    public Project createProject(ProjectDTO dto) {
        Project project = new Project();
        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());
        project.setStatus(dto.getStatus() != null
                ? dto.getStatus() : ProjectStatus.PLANNING);
        return projectRepository.save(project);
    }

    @Transactional(readOnly = true)
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Project getById(Long id) {
        return projectRepository.findById(id)
                .orElseThrow(() ->
                        new ProjectNotFoundException(id));
    }

    public Project updateProject(Long id, ProjectDTO dto) {
        Project project = getById(id);
        if (project.getStatus() == ProjectStatus.COMPLETED) {
            throw new ProjectCompletedException(id);
        }
        project.setName(dto.getName());
        project.setDescription(dto.getDescription());
        project.setEndDate(dto.getEndDate());
        if (dto.getStatus() != null) {
            project.setStatus(dto.getStatus());
        }
        return projectRepository.save(project);
    }

    public void deleteProject(Long id) {
        Project project = getById(id);
        projectRepository.delete(project);
    }

    public Project addEmployee(Long projectId, Long empId) {
        Project project = getById(projectId);
        Employee emp = employeeRepository.findById(empId)
                .orElseThrow(() ->
                        new EmployeeNotFoundException(empId));
        project.getTeamMembers().add(emp);
        return projectRepository.save(project);
    }

    public Project addTask(Long projectId, Long taskId) {
        Project project = getById(projectId);
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() ->
                        new TaskNotFoundException(taskId));
        //task.setProject(project);
        taskRepository.save(task);
        return project;
    }

    @Transactional(readOnly = true)
    public double getProgress(Long id) {
        return getById(id).calculateProgress();
    }

    @Transactional(readOnly = true)
    public List<Project> getByDateRange(
            LocalDateTime start, LocalDateTime end) {
        return projectRepository
                .findByEndDateBetween(start, end);
    }
}