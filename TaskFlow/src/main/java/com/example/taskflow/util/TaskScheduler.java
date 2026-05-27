package com.example.taskflow.util;

import com.example.taskflow.entity.Task;
import com.example.taskflow.enums.TaskStatus;
import com.example.taskflow.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

@Component
public class TaskScheduler {

    @Autowired
    private TaskRepository taskRepository;

    @Scheduled(cron = "0 0 9 * * ?")
    public void sendDueDateReminders() {
        List<Task> dueTasks = taskRepository.findByDueDateBefore(LocalDateTime.now().plusDays(1));
        dueTasks.forEach(t -> System.out.println("Reminder for: " + t.getTitle()));
    }
   
    @Scheduled(cron = "0 0 17 ? * FRI")
    public void generateWeeklyReports() {
        System.out.println("Generating weekly report: " + LocalDateTime.now());
    }



    @Scheduled(fixedRate = 3600000)
    public void markOverdueTasks() {
        List<TaskStatus> done = Arrays.asList(TaskStatus.COMPLETED, TaskStatus.CANCELLED);
        List<Task> overdue = taskRepository.findOverdueTasks(LocalDateTime.now(), done);
        overdue.forEach(task -> {
            System.out.println("Overdue task: "+ task.getTitle());
        });
    }
}