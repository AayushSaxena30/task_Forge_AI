package com.company.workspace.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private String domain; // e.g., "FinTech", "HealthTech", "Logistics", "EdTech"

    @Column(nullable = false)
    private Double budgetInRupees; // e.g., 4500000.0 (₹45 Lakhs)

    @Column(nullable = false)
    private Double spentInRupees;

    @Column(nullable = false)
    private String status; // ON_TRACK, AT_RISK, DELAYED, COMPLETED

    @Column(length = 1000)
    private String techStack; // e.g. "React Native, Spring Boot, PostgreSQL, AWS"

    private Long managerId;
    private String managerName;

    private Long teamLeadId;
    private String teamLeadName;

    private LocalDate deadline;
    private LocalDateTime createdAt;

    public Project() {
        this.createdAt = LocalDateTime.now();
    }

    public Project(Long id, String title, String description, String domain, Double budgetInRupees, Double spentInRupees, String status, String techStack, Long managerId, String managerName, Long teamLeadId, String teamLeadName, LocalDate deadline) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.domain = domain;
        this.budgetInRupees = budgetInRupees;
        this.spentInRupees = spentInRupees;
        this.status = status;
        this.techStack = techStack;
        this.managerId = managerId;
        this.managerName = managerName;
        this.teamLeadId = teamLeadId;
        this.teamLeadName = teamLeadName;
        this.deadline = deadline;
        this.createdAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }

    public Double getBudgetInRupees() { return budgetInRupees; }
    public void setBudgetInRupees(Double budgetInRupees) { this.budgetInRupees = budgetInRupees; }

    public Double getSpentInRupees() { return spentInRupees; }
    public void setSpentInRupees(Double spentInRupees) { this.spentInRupees = spentInRupees; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getTechStack() { return techStack; }
    public void setTechStack(String techStack) { this.techStack = techStack; }

    public Long getManagerId() { return managerId; }
    public void setManagerId(Long managerId) { this.managerId = managerId; }

    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }

    public Long getTeamLeadId() { return teamLeadId; }
    public void setTeamLeadId(Long teamLeadId) { this.teamLeadId = teamLeadId; }

    public String getTeamLeadName() { return teamLeadName; }
    public void setTeamLeadName(String teamLeadName) { this.teamLeadName = teamLeadName; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
