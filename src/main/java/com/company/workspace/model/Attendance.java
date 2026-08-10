package com.company.workspace.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "attendance_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long employeeId;

    private String employeeName;

    @Column(nullable = false)
    @Builder.Default
    private LocalDate workDate = LocalDate.now();

    private LocalTime clockInTime;
    private LocalTime clockOutTime;

    private String location; // e.g., "Lucknow Tech Park, UP"
    
    @Builder.Default
    private String status = "CLOCKED_IN"; 
    
    private Double hoursWorked;

    @PrePersist
    public void prePersist() {
        if (this.workDate == null) {
            this.workDate = LocalDate.now();
        }
        if (this.status == null) {
            this.status = "CLOCKED_IN";
        }
    }
}
