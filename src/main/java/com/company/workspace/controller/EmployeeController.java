package com.company.workspace.controller;

import com.company.workspace.model.Employee;
import com.company.workspace.model.Role;
import com.company.workspace.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
}
