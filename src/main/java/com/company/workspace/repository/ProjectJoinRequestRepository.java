package com.company.workspace.repository;

import com.company.workspace.model.ProjectJoinRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectJoinRequestRepository extends JpaRepository<ProjectJoinRequest, Long> {
    List<ProjectJoinRequest> findByEmployeeId(Long employeeId);
    List<ProjectJoinRequest> findByProjectId(Long projectId);
    List<ProjectJoinRequest> findByStatus(String status);
}
