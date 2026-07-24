package com.company.workspace.controller;

import com.company.workspace.model.Project;
import com.company.workspace.repository.EmployeeRepository;
import com.company.workspace.repository.ProjectRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping("/ceo-stats")
    public Map<String, Object> getCeoStats() {
        Map<String, Object> stats = new HashMap<>();
        List<Project> projects = projectRepository.findAll();

        double totalBudget = projects.stream().mapToDouble(Project::getBudgetInRupees).sum();
        double totalSpent = projects.stream().mapToDouble(Project::getSpentInRupees).sum();
        long activeProjects = projects.stream().filter(p -> !"COMPLETED".equals(p.getStatus())).count();
        long atRiskProjects = projects.stream().filter(p -> "AT_RISK".equals(p.getStatus()) || "DELAYED".equals(p.getStatus())).count();
        long totalEmployees = employeeRepository.count();

        stats.put("activeProjects", activeProjects);
        stats.put("totalProjects", projects.size());
        stats.put("atRiskProjects", atRiskProjects);
        stats.put("totalBudgetInRupees", totalBudget);
        stats.put("totalSpentInRupees", totalSpent);
        stats.put("totalEmployees", totalEmployees);
        stats.put("workforceProductivityPercent", 94);
        stats.put("companyAttendanceRatePercent", 96.5);

        // Department breakdown
        Map<String, Integer> deptCount = new HashMap<>();
        deptCount.put("Engineering", 12);
        deptCount.put("AI & Data Science", 6);
        deptCount.put("Mobile & UI/UX", 5);
        deptCount.put("Product & QA", 4);
        stats.put("departmentBreakdown", deptCount);

        return stats;
    }
}
