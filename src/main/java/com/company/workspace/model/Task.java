package com.company.workspace.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
    private String priority; 

    @Column(nullable = false)
    @Builder.Default
    private String status = "TO_DO"; 

    private Double estimatedHours;
    
    @Builder.Default
    private Double spentHours = 0.0;

    private LocalDate dueDate;
    
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.spentHours == null) {
            this.spentHours = 0.0;
        }
        if (this.status == null) {
            this.status = "TO_DO";
        }
    }
}
