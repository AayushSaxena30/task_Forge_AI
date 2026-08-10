package com.company.workspace.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "projects")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private String domain; 

    @Column(nullable = false)
    private Double budgetInRupees; 

    @Column(nullable = false)
    private Double spentInRupees;

    @Column(nullable = false)
    private String status; 

    @Column(length = 1000)
    private String techStack; 

    private Long managerId;
    private String managerName;

    private Long teamLeadId;
    private String teamLeadName;

    private String coverImageUrl;
    
    @Builder.Default
    private String projectLevel = "Level 2: Active Development"; 
    
    @Builder.Default
    private Boolean isUpcoming = false; 

    @Builder.Default
    private String clientName = "Enterprise Client";
    
    @Column(length = 1500)
    @Builder.Default
    private String clientDescription = "Leading enterprise industry partner.";
    
    @Builder.Default
    private Integer completionPercentage = 50; 
    
    @Builder.Default
    private Integer daysRemaining = 90; 

    private LocalDate deadline;
    
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.isUpcoming == null) {
            this.isUpcoming = false;
        }
        if (this.projectLevel == null) {
            this.projectLevel = "Level 2: Active Development";
        }
        if (this.clientName == null) {
            this.clientName = "Enterprise Client";
        }
        if (this.clientDescription == null) {
            this.clientDescription = "Leading enterprise industry partner.";
        }
        if (this.completionPercentage == null) {
            this.completionPercentage = 50;
        }
        if (this.daysRemaining == null) {
            this.daysRemaining = 90;
        }
    }
}
