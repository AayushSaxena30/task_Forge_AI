package com.company.workspace.dto;

import java.util.List;

public class CandidateMatch {
    private Long id;
    private String name;
    private String designation;
    private String department;
    private String location;
    private String avatarUrl;
    private Integer matchScore;
    private List<String> matchedSkills;
    private Integer bandwidth;
    private Double rating;
    private String suggestedRole;
    private String currentProjectTitle;
    private String availableFromDate;
    private String availabilityStatus;

    public CandidateMatch() {}

    public CandidateMatch(Long id, String name, String designation, String department, String location, String avatarUrl, Integer matchScore, List<String> matchedSkills, Integer bandwidth, Double rating, String suggestedRole, String currentProjectTitle, String availableFromDate, String availabilityStatus) {
        this.id = id;
        this.name = name;
        this.designation = designation;
        this.department = department;
        this.location = location;
        this.avatarUrl = avatarUrl;
        this.matchScore = matchScore;
        this.matchedSkills = matchedSkills;
        this.bandwidth = bandwidth;
        this.rating = rating;
        this.suggestedRole = suggestedRole;
        this.currentProjectTitle = currentProjectTitle;
        this.availableFromDate = availableFromDate;
        this.availabilityStatus = availabilityStatus;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getAvatarUrl() { return avatarUrl; }
    public void setAvatarUrl(String avatarUrl) { this.avatarUrl = avatarUrl; }

    public Integer getMatchScore() { return matchScore; }
    public void setMatchScore(Integer matchScore) { this.matchScore = matchScore; }

    public List<String> getMatchedSkills() { return matchedSkills; }
    public void setMatchedSkills(List<String> matchedSkills) { this.matchedSkills = matchedSkills; }

    public Integer getBandwidth() { return bandwidth; }
    public void setBandwidth(Integer bandwidth) { this.bandwidth = bandwidth; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public String getSuggestedRole() { return suggestedRole; }
    public void setSuggestedRole(String suggestedRole) { this.suggestedRole = suggestedRole; }

    public String getCurrentProjectTitle() { return currentProjectTitle; }
    public void setCurrentProjectTitle(String currentProjectTitle) { this.currentProjectTitle = currentProjectTitle; }

    public String getAvailableFromDate() { return availableFromDate; }
    public void setAvailableFromDate(String availableFromDate) { this.availableFromDate = availableFromDate; }

    public String getAvailabilityStatus() { return availabilityStatus; }
    public void setAvailabilityStatus(String availabilityStatus) { this.availabilityStatus = availabilityStatus; }
}
