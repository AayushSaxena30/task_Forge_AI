package com.company.workspace.controller;

import com.company.workspace.model.Attendance;
import com.company.workspace.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin(origins = "*")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/update-status")
    public Attendance updateStatus(@RequestBody Map<String, Object> payload) {
        Long employeeId = Long.valueOf(payload.get("employeeId").toString());
        String status = payload.getOrDefault("status", "ONSITE").toString();
        return attendanceService.updateAttendanceStatus(employeeId, status);
    }

    @PostMapping("/clock-in")
    public Attendance clockIn(@RequestBody Map<String, Object> payload) {
        Long employeeId = Long.valueOf(payload.get("employeeId").toString());
        String location = payload.get("location") != null ? payload.get("location").toString() : "Prestige Tech Park, Bengaluru";
        return attendanceService.clockIn(employeeId, location);
    }

    @PostMapping("/clock-out")
    public Attendance clockOut(@RequestBody Map<String, Object> payload) {
        Long employeeId = Long.valueOf(payload.get("employeeId").toString());
        return attendanceService.clockOut(employeeId);
    }

    @GetMapping("/today/{employeeId}")
    public Optional<Attendance> getTodayAttendance(@PathVariable Long employeeId) {
        return attendanceService.getTodayAttendance(employeeId);
    }

    @GetMapping("/employee/{employeeId}")
    public List<Attendance> getEmployeeHistory(@PathVariable Long employeeId) {
        return attendanceService.getEmployeeHistory(employeeId);
    }

    @GetMapping("/today-all")
    public List<Attendance> getTodayCompanyAttendance() {
        return attendanceService.getTodayCompanyAttendance();
    }
}
