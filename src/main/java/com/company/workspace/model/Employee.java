package com.company.workspace.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private String designation;

    @Column(length = 1000)
    private String skills; 

    @Column(nullable = false)
    private Integer bandwidth; 

    @Column(nullable = false)
    private Double rating; 

    @Column(nullable = false)
    private String location; // e.g. "Lucknow, UP"

    private String phoneNumber;
    private Long currentProjectId;
    private String currentProjectTitle;
    private String availableFrom;
    
    @Builder.Default
    private String attendanceStatus = "ONSITE"; 

    private String avatarUrl;

    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();

    @PrePersist
    public void prePersist() {
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
        if (this.attendanceStatus == null) {
            this.attendanceStatus = "ONSITE";
        }
    }
}
