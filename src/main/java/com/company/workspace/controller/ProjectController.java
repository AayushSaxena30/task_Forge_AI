package com.company.workspace.controller;

import com.company.workspace.dto.CreateProjectWithTeamRequest;
import com.company.workspace.model.Project;
import com.company.workspace.service.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins = "*")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    @GetMapping
    public List<Project> getAllProjects() {
        return projectService.getAllProjects();
    }

    @GetMapping("/manager/{managerId}")
    public List<Project> getProjectsByManager(@PathVariable Long managerId) {
        return projectService.getProjectsByManager(managerId);
    }

    @GetMapping("/team-lead/{teamLeadId}")
    public List<Project> getProjectsByTeamLead(@PathVariable Long teamLeadId) {
        return projectService.getProjectsByTeamLead(teamLeadId);
    }

    @PostMapping
    public Project createProject(@RequestBody Project project) {
        return projectService.saveProject(project);
    }

    @PostMapping("/create-with-team")
    public Project createProjectWithTeam(@RequestBody CreateProjectWithTeamRequest request) {
        return projectService.createProjectWithTeam(request);
    }
}
