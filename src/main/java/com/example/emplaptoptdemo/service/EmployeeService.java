package com.example.emplaptoptdemo.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.emplaptoptdemo.model.Employee;
import com.example.emplaptoptdemo.repo.EmployeeRepo;

@Service
public class EmployeeService {

    private final EmployeeRepo repo;
    private final EmailService emailService;

    public EmployeeService(EmployeeRepo repo, EmailService emailService) {
        this.repo = repo;
        this.emailService = emailService;
    }

    public Employee saveEmployee(Employee emp) {
        Employee saved = repo.save(emp);
        if (saved.getEmail() != null && !saved.getEmail().isEmpty()) {
            emailService.sendWelcomeEmail(saved.getEmail(), saved.getName());
        }
        return saved;
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee getById(int id) {
        return repo.findById(id).orElse(null);
    }

    public String updateSalary(int id, int newSalary) {
        Employee emp = repo.findById(id).orElse(null);
        if (emp != null) {
            emp.setSalary(newSalary);
            repo.save(emp);
            return "Salary updated for " + emp.getName();
        }
        return "Employee ID not found";
    }

    public String deleteById(int id) {
        repo.deleteById(id);
        return "Deleted employee ID: " + id;
    }

    public List<Employee> filterHighEarners(int salary, String dept) {
        return repo.findHighEarnersInDept(salary, dept);
    }
}