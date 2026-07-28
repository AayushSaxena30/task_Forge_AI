package com.company.workspace.repository;

import com.company.workspace.model.Employee;
import com.company.workspace.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    List<Employee> findByRole(Role role);
    List<Employee> findByDepartment(String department);
    List<Employee> findByAttendanceStatus(String attendanceStatus);
}
