package com.company.workspace.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "employees")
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
    private String location; 

    private String phoneNumber;
    private Long currentProjectId;
    private String currentProjectTitle;
    private String availableFrom;
    private String attendanceStatus; 

    private String avatarUrl;

    private LocalDateTime createdAt;

    public Employee() {
        this.createdAt = LocalDateTime.now();
        this.attendanceStatus = "ONSITE";
    }

    public Employee(Long id, String name, String email, Role role, String department, String designation, String skills, Integer bandwidth, Double rating, String location, String phoneNumber, Long currentProjectId, String currentProjectTitle, String availableFrom, String attendanceStatus, String avatarUrl) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.department = department;
        this.designation = designation;
        this.skills = skills;
        this.bandwidth = bandwidth;
        this.rating = rating;
        this.location = location;
        this.phoneNumber = phoneNumber;
        this.currentProjectId = currentProjectId;
        this.currentProjectTitle = currentProjectTitle;
        this.availableFrom = availableFrom;
        this.attendanceStatus = attendanceStatus != null ? attendanceStatus : "ONSITE";
        this.avatarUrl = avatarUrl;
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getSkills() { return skills; }
    public void setSkills(String skills) { this.skills = skills; }

    public Integer getBandwidth() { return bandwidth; }
    public void setBandwidth(Integer bandwidth) { this.bandwidth = bandwidth; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public Long getCurrentProjectId() { return currentProjectId; }
    public void setCurrentProjectId(Long currentProjectId) { this.currentProjectId = currentProjectId; }

    public String getCurrentProjectTitle() { return currentProjectTitle; }
    public void setCurrentProjectTitle(String currentProjectTitle) { this.currentProjectTitle = currentProjectTitle; }

    public String getAvailableFrom() { return availableFrom; }
    public void setAvailableFrom(String availableFrom) { this.availableFrom = availableFrom; }

    public String getAttendanceStatus() { return attendanceStatus; }
    public void setAttendanceStatus(String attendanceStatus) { this.attendanceStatus = attendanceStatus; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
