package com.company.workspace.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "project_join_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectJoinRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long projectId;

    @Column(nullable = false)
    private String projectTitle;

    @Column(nullable = false)
    private Long employeeId;

    @Column(nullable = false)
    private String employeeName;

    private String employeeDesignation;

    @Column(length = 1000)
    private String message;

    @Column(nullable = false)
    @Builder.Default
    private String status = "PENDING"; 

    @Builder.Default
    private LocalDateTime requestedAt = LocalDateTime.now();

    public ProjectJoinRequest(Long projectId, String projectTitle, Long employeeId, String employeeName, String employeeDesignation, String message) {
        this.projectId = projectId;
        this.projectTitle = projectTitle;
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.employeeDesignation = employeeDesignation;
        this.message = message;
        this.status = "PENDING";
        this.requestedAt = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (this.requestedAt == null) {
            this.requestedAt = LocalDateTime.now();
        }
        if (this.status == null) {
            this.status = "PENDING";
        }
    }
}
