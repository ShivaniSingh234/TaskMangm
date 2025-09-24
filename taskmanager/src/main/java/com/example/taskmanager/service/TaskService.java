package com.example.taskmanager.service;

import com.example.taskmanager.model.*;
import com.example.taskmanager.repository.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepo;
    private final UserRepository userRepo;

    public TaskService(TaskRepository taskRepo, UserRepository userRepo) {
        this.taskRepo = taskRepo; this.userRepo = userRepo;
    }

    public Task createTask(Task task) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        User creator = userRepo.findByUsername(username).orElseThrow();
        task.setCreatedBy(creator);
        return taskRepo.save(task);
    }

    public Task assignTask(Long taskId, Long userId) {
        Task t = taskRepo.findById(taskId).orElseThrow();
        User u = userRepo.findById(userId).orElseThrow();
        t.setAssignedTo(u);
        return taskRepo.save(t);
    }

    public List<Task> getAllTasks() { return taskRepo.findAll(); }
    public Task updateTask(Long id, Task updated) {
        Task t = taskRepo.findById(id).orElseThrow();
        t.setTitle(updated.getTitle());
        t.setDescription(updated.getDescription());
        t.setStatus(updated.getStatus());
        t.setDueDate(updated.getDueDate());
        return taskRepo.save(t);
    }
    public void deleteTask(Long id) { taskRepo.deleteById(id); }
}
