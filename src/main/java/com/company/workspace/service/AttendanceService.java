package com.company.workspace.service;

import com.company.workspace.model.Attendance;
import com.company.workspace.repository.AttendanceRepository;
import com.company.workspace.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public Attendance updateAttendanceStatus(Long employeeId, String status) {
        employeeRepository.findById(employeeId).ifPresent(emp -> {
            emp.setAttendanceStatus(status);
            employeeRepository.save(emp);
        });

        LocalDate today = LocalDate.now();
        Optional<Attendance> existing = attendanceRepository.findByEmployeeIdAndWorkDate(employeeId, today);
        Attendance att;
        if (existing.isPresent()) {
            att = existing.get();
        } else {
            att = new Attendance();
            att.setEmployeeId(employeeId);
            att.setEmployeeName(employeeRepository.findById(employeeId).map(e -> e.getName()).orElse("Employee"));
            att.setWorkDate(today);
            att.setClockInTime(LocalTime.now());
            att.setLocation("Prestige Tech Park, Bengaluru");
            att.setHoursWorked(8.0);
        }
        att.setStatus(status);
        return attendanceRepository.save(att);
    }

    public Attendance clockIn(Long employeeId, String location) {
        employeeRepository.findById(employeeId).ifPresent(emp -> {
            emp.setAttendanceStatus("ONSITE");
            employeeRepository.save(emp);
        });

        LocalDate today = LocalDate.now();
        Optional<Attendance> existing = attendanceRepository.findByEmployeeIdAndWorkDate(employeeId, today);

        if (existing.isPresent()) {
            Attendance att = existing.get();
            att.setStatus("CLOCKED_IN");
            att.setClockInTime(LocalTime.now());
            if (location != null && !location.isEmpty()) {
                att.setLocation(location);
            }
            return attendanceRepository.save(att);
        }

        Attendance attendance = new Attendance();
        attendance.setEmployeeId(employeeId);
        attendance.setEmployeeName(employeeRepository.findById(employeeId).map(e -> e.getName()).orElse("Employee"));
        attendance.setWorkDate(today);
        attendance.setClockInTime(LocalTime.now());
        attendance.setLocation(location != null ? location : "Prestige Tech Park, Bengaluru");
        attendance.setStatus("CLOCKED_IN");
        attendance.setHoursWorked(0.0);

        return attendanceRepository.save(attendance);
    }

    public Attendance clockOut(Long employeeId) {
        LocalDate today = LocalDate.now();
        Attendance attendance = attendanceRepository.findByEmployeeIdAndWorkDate(employeeId, today)
                .orElseThrow(() -> new RuntimeException("No clock-in record found for today"));

        LocalTime clockOutTime = LocalTime.now();
        attendance.setClockOutTime(clockOutTime);
        attendance.setStatus("PRESENT");

        if (attendance.getClockInTime() != null) {
            long minutes = Duration.between(attendance.getClockInTime(), clockOutTime).toMinutes();
            double hours = Math.round((minutes / 60.0) * 10.0) / 10.0;
            attendance.setHoursWorked(hours > 0 ? hours : 8.0);
        } else {
            attendance.setHoursWorked(8.0);
        }

        return attendanceRepository.save(attendance);
    }

    public Optional<Attendance> getTodayAttendance(Long employeeId) {
        return attendanceRepository.findByEmployeeIdAndWorkDate(employeeId, LocalDate.now());
    }

    public List<Attendance> getEmployeeHistory(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId);
    }

    public List<Attendance> getTodayCompanyAttendance() {
        return attendanceRepository.findByWorkDate(LocalDate.now());
    }
}
