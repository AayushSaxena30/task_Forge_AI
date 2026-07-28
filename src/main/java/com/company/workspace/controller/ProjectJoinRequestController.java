package com.company.workspace.controller;

import com.company.workspace.model.ProjectJoinRequest;
import com.company.workspace.repository.ProjectJoinRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/join-requests")
@CrossOrigin(origins = "*")
public class ProjectJoinRequestController {

    @Autowired
    private ProjectJoinRequestRepository joinRequestRepository;

    @GetMapping
    public List<ProjectJoinRequest> getAllRequests() {
        return joinRequestRepository.findAll();
    }

    @GetMapping("/employee/{employeeId}")
    public List<ProjectJoinRequest> getRequestsByEmployee(@PathVariable Long employeeId) {
        return joinRequestRepository.findByEmployeeId(employeeId);
    }

    @PostMapping
    public ProjectJoinRequest createRequest(@RequestBody ProjectJoinRequest request) {
        return joinRequestRepository.save(request);
    }

    @PutMapping("/{id}/status")
    public ProjectJoinRequest updateStatus(@PathVariable Long id, @RequestBody Map<String, String> statusPayload) {
        String newStatus = statusPayload.getOrDefault("status", "APPROVED");
        return joinRequestRepository.findById(id).map(req -> {
            req.setStatus(newStatus);
            return joinRequestRepository.save(req);
        }).orElseThrow(() -> new RuntimeException("Request not found"));
    }
}
