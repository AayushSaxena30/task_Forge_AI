package com.company.workspace.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "attendance_records")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long employeeId;

    private String employeeName;

    @Column(nullable = false)
    private LocalDate workDate;

    private LocalTime clockInTime;
    private LocalTime clockOutTime;

    private String location; // e.g., "Prestige Tech Park, Bengaluru"
    private String status; // PRESENT, WORK_FROM_HOME, ON_LEAVE, CLOCKED_IN
    private Double hoursWorked;

    public Attendance() {
        this.workDate = LocalDate.now();
        this.status = "CLOCKED_IN";
    }

    public Attendance(Long employeeId, String employeeName, LocalDate workDate, LocalTime clockInTime, LocalTime clockOutTime, String location, String status, Double hoursWorked) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.workDate = workDate;
        this.clockInTime = clockInTime;
        this.clockOutTime = clockOutTime;
        this.location = location;
        this.status = status;
        this.hoursWorked = hoursWorked;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getEmployeeId() { return employeeId; }
    public void setEmployeeId(Long employeeId) { this.employeeId = employeeId; }

    public String getEmployeeName() { return employeeName; }
    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }

    public LocalDate getWorkDate() { return workDate; }
    public void setWorkDate(LocalDate workDate) { this.workDate = workDate; }

    public LocalTime getClockInTime() { return clockInTime; }
    public void setClockInTime(LocalTime clockInTime) { this.clockInTime = clockInTime; }

    public LocalTime getClockOutTime() { return clockOutTime; }
    public void setClockOutTime(LocalTime clockOutTime) { this.clockOutTime = clockOutTime; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(Double hoursWorked) { this.hoursWorked = hoursWorked; }
}
