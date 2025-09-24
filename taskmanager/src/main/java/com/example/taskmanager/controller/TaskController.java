package com.example.taskmanager.controller;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.service.TaskService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {
    private final TaskService service;
    public TaskController(TaskService service){ this.service = service; }

    @PostMapping
    public Task createTask(@RequestBody Task task){ return service.createTask(task); }

    @GetMapping
    public List<Task> list() { return service.getAllTasks(); }

    @PutMapping("/{id}")
    public Task update(@PathVariable Long id, @RequestBody Task task){ return service.updateTask(id, task); }

    // Assign task - allow only ADMIN for simplicity
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}/assign/{userId}")
    public Task assign(@PathVariable Long id, @PathVariable Long userId){ return service.assignTask(id, userId); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){ service.deleteTask(id); }
}
