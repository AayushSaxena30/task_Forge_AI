package com.company.workspace.service;

import com.company.workspace.dto.CreateProjectWithTeamRequest;
import com.company.workspace.model.Project;
import com.company.workspace.model.ProjectMember;
import com.company.workspace.repository.EmployeeRepository;
import com.company.workspace.repository.ProjectMemberRepository;
import com.company.workspace.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private ProjectMemberRepository projectMemberRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    public List<Project> getProjectsByManager(Long managerId) {
        return projectRepository.findByManagerId(managerId);
    }

    public List<Project> getProjectsByTeamLead(Long teamLeadId) {
        return projectRepository.findByTeamLeadId(teamLeadId);
    }

    public Project saveProject(Project project) {
        if (project.getSpentInRupees() == null) {
            project.setSpentInRupees(0.0);
        }
        if (project.getStatus() == null) {
            project.setStatus("ON_TRACK");
        }
        if (project.getProjectLevel() == null) {
            project.setProjectLevel("Level 1: Inception & Architecture");
        }
        if (project.getIsUpcoming() == null) {
            project.setIsUpcoming(false);
        }
        if (project.getCoverImageUrl() == null || project.getCoverImageUrl().trim().isEmpty()) {
            project.setCoverImageUrl("https://images.unsplash.com/photo-1522071820081-009f0129c71c?auto=format&fit=crop&w=800&q=80");
        }
        if (project.getClientName() == null || project.getClientName().trim().isEmpty()) {
            project.setClientName("Enterprise Partner Client");
        }
        if (project.getClientDescription() == null || project.getClientDescription().trim().isEmpty()) {
            project.setClientDescription("Premier corporate partner driving Digital Transformation initiatives.");
        }
        if (project.getCompletionPercentage() == null) {
            project.setCompletionPercentage(35);
        }
        if (project.getDaysRemaining() == null) {
            project.setDaysRemaining(120);
        }
        if (project.getDeadline() == null) {
            project.setDeadline(LocalDate.now().plusMonths(4));
        }
        return projectRepository.save(project);
    }

    public Project createProjectWithTeam(CreateProjectWithTeamRequest req) {
        Project project = new Project();
        project.setTitle(req.getTitle());
        project.setDescription(req.getDescription());
        project.setDomain(req.getDomain());
        project.setBudgetInRupees(req.getBudgetInRupees() != null ? req.getBudgetInRupees() : 3500000.0);
        project.setSpentInRupees(0.0);
        project.setStatus("ON_TRACK");
        project.setTechStack(req.getTechStack() != null ? String.join(", ", req.getTechStack()) : "Java, Spring Boot, React");
        project.setManagerId(req.getManagerId() != null ? req.getManagerId() : 2L);
        project.setManagerName(employeeRepository.findById(project.getManagerId()).map(e -> e.getName()).orElse("Priya Nair"));
        project.setTeamLeadId(req.getTeamLeadId() != null ? req.getTeamLeadId() : 3L);
        project.setTeamLeadName(employeeRepository.findById(project.getTeamLeadId()).map(e -> e.getName()).orElse("Rohan Verma"));
        project.setDeadline(req.getDeadline() != null ? req.getDeadline() : LocalDate.now().plusMonths(3));
        project.setCoverImageUrl("https://images.unsplash.com/photo-1551434678-e076c223a692?auto=format&fit=crop&w=800&q=80");
        project.setProjectLevel("Level 2: Active Development");
        project.setIsUpcoming(false);
        project.setClientName("Global Strategic Client");
        project.setClientDescription("Leading industry enterprise scaling automated digital systems.");
        project.setCompletionPercentage(25);
        project.setDaysRemaining(150);

        Project savedProject = projectRepository.save(project);

        if (req.getMemberEmployeeIds() != null) {
            for (Long empId : req.getMemberEmployeeIds()) {
                employeeRepository.findById(empId).ifPresent(emp -> {
                    ProjectMember member = new ProjectMember(savedProject.getId(), emp.getId(), emp.getDesignation());
                    projectMemberRepository.save(member);

                    emp.setCurrentProjectId(savedProject.getId());
                    emp.setCurrentProjectTitle(savedProject.getTitle());
                    int newBandwidth = Math.max(10, (emp.getBandwidth() != null ? emp.getBandwidth() : 80) - 25);
                    emp.setBandwidth(newBandwidth);
                    employeeRepository.save(emp);
                });
            }
        }

        return savedProject;
    }
}
