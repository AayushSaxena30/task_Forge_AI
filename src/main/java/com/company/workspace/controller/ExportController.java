package com.company.workspace.controller;

import com.company.workspace.model.Employee;
import com.company.workspace.model.Project;
import com.company.workspace.repository.EmployeeRepository;
import com.company.workspace.repository.ProjectRepository;
import com.company.workspace.service.ExportService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/export")
public class ExportController {

    @Autowired
    private ExportService exportService;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ProjectRepository projectRepository;

    @GetMapping("/attendance/excel")
    public ResponseEntity<byte[]> exportAttendanceExcel(@RequestParam(value = "status", required = false) String status) {
        try {
            List<Employee> employees = getFilteredEmployees(status);
            byte[] excelBytes = exportService.generateAttendanceExcel(employees);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
            headers.setContentDispositionFormData("attachment", "attendance_sheet.xlsx");
            headers.setCacheControl("must-revalidate, post-check=0, pre-check=0");

            return new ResponseEntity<>(excelBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/attendance/pdf")
    public ResponseEntity<byte[]> exportAttendancePdf(@RequestParam(value = "status", required = false) String status) {
        try {
            List<Employee> employees = getFilteredEmployees(status);
            byte[] pdfBytes = exportService.generateAttendancePdf(employees);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "attendance_roster.pdf");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/expenditure/excel")
    public ResponseEntity<byte[]> exportExpenditureExcel() {
        try {
            List<Project> projects = projectRepository.findAll();
            byte[] excelBytes = exportService.generateExpenditureExcel(projects);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
            headers.setContentDispositionFormData("attachment", "project_expenditure_report.xlsx");

            return new ResponseEntity<>(excelBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/expenditure/pdf")
    public ResponseEntity<byte[]> exportExpenditurePdf() {
        try {
            List<Project> projects = projectRepository.findAll();
            byte[] pdfBytes = exportService.generateExpenditurePdf(projects);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "project_expenditure_report.pdf");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/roster/excel")
    public ResponseEntity<byte[]> exportRosterExcel() {
        try {
            List<Employee> employees = employeeRepository.findAll();
            byte[] excelBytes = exportService.generateEmployeeRosterExcel(employees);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
            headers.setContentDispositionFormData("attachment", "corporate_staff_roster.xlsx");

            return new ResponseEntity<>(excelBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @GetMapping("/roster/pdf")
    public ResponseEntity<byte[]> exportRosterPdf() {
        try {
            List<Employee> employees = employeeRepository.findAll();
            byte[] pdfBytes = exportService.generateEmployeeRosterPdf(employees);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "corporate_staff_roster.pdf");

            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    private List<Employee> getFilteredEmployees(String status) {
        if (status != null && !status.isEmpty()) {
            return employeeRepository.findByAttendanceStatus(status.toUpperCase());
        }
        return employeeRepository.findAll();
    }
}
