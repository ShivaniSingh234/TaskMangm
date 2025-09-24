package com.example.taskmanager.dto;

import com.example.taskmanager.model.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class TaskDTO {
    private Long id;

    @NotBlank(message = "title is required")
    private String title;

    private String description;

    private Status status; // TODO, IN_PROGRESS, DONE

    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dueDate;

    private Long assignedToId; // id of user assigned
    private Long createdById;  // id of creator (optional for responses)

    public TaskDTO() {}

    public TaskDTO(Long id, String title, String description, Status status,
                   LocalDate dueDate, Long assignedToId, Long createdById) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.dueDate = dueDate;
        this.assignedToId = assignedToId;
        this.createdById = createdById;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public Long getAssignedToId() {
        return assignedToId;
    }

    public void setAssignedToId(Long assignedToId) {
        this.assignedToId = assignedToId;
    }

    public Long getCreatedById() {
        return createdById;
    }

    public void setCreatedById(Long createdById) {
        this.createdById = createdById;
    }
}
