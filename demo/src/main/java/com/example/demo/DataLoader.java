package com.example.demo;

import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final EmployeeRepository employeeRepository;

    public DataLoader(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if(employeeRepository.count() == 0) {
            employeeRepository.save(new Employee(null, "Gelila", "Gelila", "Test@123"));
            employeeRepository.save(new Employee(null, "Dejen", "Dejen", "Test@123"));
            employeeRepository.save(new Employee(null, "Fikadu", "Fikadu", "Test@123"));
            employeeRepository.save(new Employee(null, "Rebka", "Rebka", "Test@123"));
            employeeRepository.save(new Employee(null, "Haile", "Haile", "Test@123"));
            employeeRepository.save(new Employee(null, "Biniyam", "Biniyam", "Test@123"));
            employeeRepository.save(new Employee(null, "Aman", "Aman", "Test@123"));
        }
    }
}
