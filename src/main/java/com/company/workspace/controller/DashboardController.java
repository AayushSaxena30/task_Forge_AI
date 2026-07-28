package com.company.workspace.controller;

import com.company.workspace.model.Employee;
import com.company.workspace.model.Project;
import com.company.workspace.repository.EmployeeRepository;
import com.company.workspace.repository.ProjectJoinRequestRepository;
import com.company.workspace.repository.ProjectMemberRepository;
import com.company.workspace.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectMemberRepository projectMemberRepository;

    @Autowired
    private ProjectJoinRequestRepository joinRequestRepository;

    @GetMapping("/ceo-stats")
    public Map<String, Object> getCeoStats() {
        Map<String, Object> stats = new HashMap<>();
        List<Project> projects = projectRepository.findAll();
        List<Employee> employees = employeeRepository.findAll();

        double totalBudget = projects.stream().mapToDouble(p -> p.getBudgetInRupees() != null ? p.getBudgetInRupees() : 0.0).sum();
        double totalSpent = projects.stream().mapToDouble(p -> p.getSpentInRupees() != null ? p.getSpentInRupees() : 0.0).sum();

        long runningProjects = projects.stream().filter(p -> p.getIsUpcoming() == null || !p.getIsUpcoming()).count();
        long upcomingProjects = projects.stream().filter(p -> p.getIsUpcoming() != null && p.getIsUpcoming()).count();
        long atRiskProjects = projects.stream().filter(p -> "AT_RISK".equals(p.getStatus()) || "DELAYED".equals(p.getStatus())).count();

        long onsiteCount = employees.stream().filter(e -> "ONSITE".equalsIgnoreCase(e.getAttendanceStatus()) || e.getAttendanceStatus() == null).count();
        long wfhCount = employees.stream().filter(e -> "WORK_FROM_HOME".equalsIgnoreCase(e.getAttendanceStatus()) || "WFH".equalsIgnoreCase(e.getAttendanceStatus())).count();
        long leaveCount = employees.stream().filter(e -> "ON_LEAVE".equalsIgnoreCase(e.getAttendanceStatus()) || "LEAVE".equalsIgnoreCase(e.getAttendanceStatus())).count();

        stats.put("activeProjects", runningProjects);
        stats.put("upcomingProjects", upcomingProjects);
        stats.put("totalProjects", projects.size());
        stats.put("atRiskProjects", atRiskProjects);
        stats.put("totalBudgetInRupees", totalBudget);
        stats.put("totalSpentInRupees", totalSpent);
        stats.put("totalEmployees", employees.size());
        stats.put("onsiteCount", onsiteCount);
        stats.put("wfhCount", wfhCount);
        stats.put("leaveCount", leaveCount);
        stats.put("workforceProductivityPercent", 94.5);
        stats.put("companyAttendanceRatePercent", Math.round(((double)(onsiteCount + wfhCount) / Math.max(1, employees.size())) * 1000.0) / 10.0);

        return stats;
    }

    @GetMapping("/manager-stats/{managerId}")
    public Map<String, Object> getManagerStats(@PathVariable Long managerId) {
        Map<String, Object> stats = new HashMap<>();
        List<Project> managedProjects = projectRepository.findByManagerId(managerId);
        if (managedProjects.isEmpty()) {
            managedProjects = projectRepository.findAll();
        }

        long pendingRequests = joinRequestRepository.findByStatus("PENDING").size();
        long teamsHandled = managedProjects.size();

        stats.put("teamsHandled", teamsHandled);
        stats.put("projects", managedProjects);
        stats.put("pendingRequestsCount", pendingRequests);

        return stats;
    }

    @GetMapping("/lead-stats/{leadId}")
    public Map<String, Object> getLeadStats(@PathVariable Long leadId) {
        Map<String, Object> stats = new HashMap<>();
        List<Project> leadProjects = projectRepository.findByTeamLeadId(leadId);
        if (leadProjects.isEmpty()) {
            leadProjects = projectRepository.findAll().stream().limit(2).collect(Collectors.toList());
        }

        List<Employee> devTeam = employeeRepository.findAll().stream()
                .filter(e -> e.getRole() == com.company.workspace.model.Role.EMPLOYEE)
                .collect(Collectors.toList());

        stats.put("projects", leadProjects);
        stats.put("teamMembers", devTeam);
        stats.put("sprintProgress", 78);
        return stats;
    }

    @GetMapping("/employee-profile/{employeeId}")
    public Map<String, Object> getEmployeeProfile(@PathVariable Long employeeId) {
        Map<String, Object> stats = new HashMap<>();
        Employee employee = employeeRepository.findById(employeeId).orElseGet(() -> {
            List<Employee> list = employeeRepository.findAll();
            return list.isEmpty() ? null : list.get(0);
        });

        stats.put("profile", employee);
        return stats;
    }
}
