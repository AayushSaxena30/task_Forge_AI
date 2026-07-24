package com.company.workspace.dto;

import java.util.List;

public class TeamRecommendationRequest {
    private String title;
    private String description;
    private String domain;
    private Double budgetInRupees;
    private List<String> techStack;
    private Integer teamSize;

    public TeamRecommendationRequest() {}

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }

    public Double getBudgetInRupees() { return budgetInRupees; }
    public void setBudgetInRupees(Double budgetInRupees) { this.budgetInRupees = budgetInRupees; }

    public List<String> getTechStack() { return techStack; }
    public void setTechStack(List<String> techStack) { this.techStack = techStack; }

    public Integer getTeamSize() { return teamSize; }
    public void setTeamSize(Integer teamSize) { this.teamSize = teamSize; }
}
