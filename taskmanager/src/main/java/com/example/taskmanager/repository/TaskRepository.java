package com.example.taskmanager.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;

public interface TaskRepository extends JpaRepository<Task, Long> {
	
	List<Task> findByAssignedTo(User user);
    List<Task> findByCreatedBy(User user);
	
}
