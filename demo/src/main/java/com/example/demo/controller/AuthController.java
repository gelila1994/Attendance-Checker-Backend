package com.example.demo.controller;

import com.example.demo.DTO.LoginRequest;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    private final EmployeeRepository employeeRepository;

    public AuthController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @PostMapping("/login")
    public Employee login(@RequestBody LoginRequest request) {
        return employeeRepository.findAll().stream()
                .filter(e -> e.getUsername().equals(request.getUsername())
                        && e.getPassword().equals(request.getPassword()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));
    }
}
