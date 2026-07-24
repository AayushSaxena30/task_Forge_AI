package com.company.workspace.dto;

import java.time.LocalDate;
import java.util.List;

public class CreateProjectWithTeamRequest {
    private String title;
    private String description;
    private String domain;
    private Double budgetInRupees;
    private List<String> techStack;
    private Long managerId;
    private Long teamLeadId;
    private List<Long> memberEmployeeIds;
    private LocalDate deadline;

    public CreateProjectWithTeamRequest() {}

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

    public Long getManagerId() { return managerId; }
    public void setManagerId(Long managerId) { this.managerId = managerId; }

    public Long getTeamLeadId() { return teamLeadId; }
    public void setTeamLeadId(Long teamLeadId) { this.teamLeadId = teamLeadId; }

    public List<Long> getMemberEmployeeIds() { return memberEmployeeIds; }
    public void setMemberEmployeeIds(List<Long> memberEmployeeIds) { this.memberEmployeeIds = memberEmployeeIds; }

    public LocalDate getDeadline() { return deadline; }
    public void setDeadline(LocalDate deadline) { this.deadline = deadline; }
}
