package com.company.workspace.controller;

import com.company.workspace.model.Employee;
import com.company.workspace.model.Role;
import com.company.workspace.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @GetMapping("/role/{roleStr}")
    public List<Employee> getEmployeesByRole(@PathVariable String roleStr) {
        Role role = Role.valueOf(roleStr.toUpperCase());
        return employeeRepository.findByRole(role);
    }

    @GetMapping("/status/{status}")
    public List<Employee> getEmployeesByStatus(@PathVariable String status) {
        List<Employee> all = employeeRepository.findAll();
        if ("ONSITE".equalsIgnoreCase(status)) {
            return all.stream().filter(e -> "ONSITE".equalsIgnoreCase(e.getAttendanceStatus()) || e.getAttendanceStatus() == null).collect(Collectors.toList());
        } else if ("WFH".equalsIgnoreCase(status) || "WORK_FROM_HOME".equalsIgnoreCase(status)) {
            return all.stream().filter(e -> "WORK_FROM_HOME".equalsIgnoreCase(e.getAttendanceStatus()) || "WFH".equalsIgnoreCase(e.getAttendanceStatus())).collect(Collectors.toList());
        } else if ("ON_LEAVE".equalsIgnoreCase(status) || "LEAVE".equalsIgnoreCase(status)) {
            return all.stream().filter(e -> "ON_LEAVE".equalsIgnoreCase(e.getAttendanceStatus()) || "LEAVE".equalsIgnoreCase(e.getAttendanceStatus())).collect(Collectors.toList());
        }
        return all;
    }
}
