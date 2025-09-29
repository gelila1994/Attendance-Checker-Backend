package com.example.demo.controller;

import com.example.demo.model.Attendance;
import com.example.demo.model.Employee;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/attendance")
@CrossOrigin
public class AttendanceController {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceController(AttendanceRepository attendanceRepository,
                                EmployeeRepository employeeRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    // Check-in by username (after login)
    @PostMapping("/check-in")
    public Attendance checkIn(@RequestParam String username) {
        Employee employee = employeeRepository.findAll().stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        boolean alreadyCheckedIn = attendanceRepository.findAll().stream()
                .anyMatch(a -> a.getEmployee().equals(employee) && a.getDate().equals(LocalDate.now()));
        if (alreadyCheckedIn) {
            throw new RuntimeException(employee.getName() + " has already checked in today.");
        }

        Attendance attendance = new Attendance();
        attendance.setEmployee(employee);
        attendance.setDate(LocalDate.now());
        attendance.setCheckInTime(LocalTime.now());
        attendance.setStatus("Present");

        return attendanceRepository.save(attendance);
    }

    // Check-out by username
    @PostMapping("/check-out")
    public Attendance checkOut(@RequestParam String username) {
        Employee employee = employeeRepository.findAll().stream()
                .filter(e -> e.getUsername().equals(username))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        Attendance attendance = attendanceRepository.findAll().stream()
                .filter(a -> a.getEmployee().equals(employee) && a.getDate().equals(LocalDate.now()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Attendance record not found for today"));

        if (attendance.getCheckOutTime() != null) {
            throw new RuntimeException(employee.getName() + " has already checked out today.");
        }

        attendance.setCheckOutTime(LocalTime.now());
        return attendanceRepository.save(attendance);
    }

    // Get all attendance records
    @GetMapping
    public List<Attendance> getAll() {
        return attendanceRepository.findAll();
    }
}
