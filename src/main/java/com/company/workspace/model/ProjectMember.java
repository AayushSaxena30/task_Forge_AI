package com.company.workspace.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "project_members")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProjectMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long projectId;

    @Column(nullable = false)
    private Long employeeId;

    private String roleInProject; 
    
    @Builder.Default
    private LocalDateTime assignedAt = LocalDateTime.now();

    public ProjectMember(Long projectId, Long employeeId, String roleInProject) {
        this.projectId = projectId;
        this.employeeId = employeeId;
        this.roleInProject = roleInProject;
        this.assignedAt = LocalDateTime.now();
    }

    @PrePersist
    public void prePersist() {
        if (this.assignedAt == null) {
            this.assignedAt = LocalDateTime.now();
        }
    }
}
