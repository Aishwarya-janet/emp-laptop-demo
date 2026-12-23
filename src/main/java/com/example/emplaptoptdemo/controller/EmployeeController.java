package com.example.emplaptoptdemo.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.example.emplaptoptdemo.model.Employee;
import com.example.emplaptoptdemo.service.EmailService;
import com.example.emplaptoptdemo.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

    private final EmployeeService service;
    private final EmailService emailService;

    public EmployeeController(EmployeeService service, EmailService emailService) {
        this.service = service;
        this.emailService = emailService;
    }

    @PostMapping("/register")
    public Employee register(@RequestBody Employee emp) {
        return service.saveEmployee(emp);
    }

    @PostMapping("/send-file")
    public String sendFile(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String body,
            @RequestParam MultipartFile file) throws Exception {
        return emailService.sendEmailWithAttachment(to, subject, body, file);
    }

    @GetMapping("/all")
    public List<Employee> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable int id) {
        return service.getById(id);
    }

    @PatchMapping("/update-salary")
    public String updateSalary(@RequestParam int id, @RequestParam int salary) {
        return service.updateSalary(id, salary);
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        return service.deleteById(id);
    }

    @GetMapping("/filter")
    public List<Employee> filter(@RequestParam int salary, @RequestParam String dept) {
        return service.filterHighEarners(salary, dept);
    }
}