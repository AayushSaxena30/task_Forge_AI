package com.company.workspace.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private Long projectId;

    private String projectTitle;

    @Column(nullable = false)
    private Long assigneeId;

    private String assigneeName;

    @Column(nullable = false)
    private String priority; // HIGH, MEDIUM, LOW

    @Column(nullable = false)
    private String status; // TO_DO, IN_PROGRESS, UNDER_REVIEW, COMPLETED

    private Double estimatedHours;
    private Double spentHours;

    private LocalDate dueDate;
    private LocalDateTime createdAt;

    public Task() {
        this.createdAt = LocalDateTime.now();
        this.spentHours = 0.0;
        this.status = "TO_DO";
    }

    public Task(Long id, String title, String description, Long projectId, String projectTitle, Long assigneeId, String assigneeName, String priority, String status, Double estimatedHours, Double spentHours, LocalDate dueDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.projectId = projectId;
        this.projectTitle = projectTitle;
        this.assigneeId = assigneeId;
        this.assigneeName = assigneeName;
        this.priority = priority;
        this.status = status;
        this.estimatedHours = estimatedHours;
        this.spentHours = spentHours != null ? spentHours : 0.0;
        this.dueDate = dueDate;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }

    public String getProjectTitle() { return projectTitle; }
    public void setProjectTitle(String projectTitle) { this.projectTitle = projectTitle; }

    public Long getAssigneeId() { return assigneeId; }
    public void setAssigneeId(Long assigneeId) { this.assigneeId = assigneeId; }

    public String getAssigneeName() { return assigneeName; }
    public void setAssigneeName(String assigneeName) { this.assigneeName = assigneeName; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getEstimatedHours() { return estimatedHours; }
    public void setEstimatedHours(Double estimatedHours) { this.estimatedHours = estimatedHours; }

    public Double getSpentHours() { return spentHours; }
    public void setSpentHours(Double spentHours) { this.spentHours = spentHours; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
