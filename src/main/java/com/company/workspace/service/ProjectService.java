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

        Project savedProject = projectRepository.save(project);

        if (req.getMemberEmployeeIds() != null) {
            for (Long empId : req.getMemberEmployeeIds()) {
                employeeRepository.findById(empId).ifPresent(emp -> {
                    ProjectMember member = new ProjectMember(savedProject.getId(), emp.getId(), emp.getDesignation());
                    projectMemberRepository.save(member);

                    // Reduce employee bandwidth by 25% for assignment
                    int newBandwidth = Math.max(10, emp.getBandwidth() - 25);
                    emp.setBandwidth(newBandwidth);
                    employeeRepository.save(emp);
                });
            }
        }

        return savedProject;
    }
}
