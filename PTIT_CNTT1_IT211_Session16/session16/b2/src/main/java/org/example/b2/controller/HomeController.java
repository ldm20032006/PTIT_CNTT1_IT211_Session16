package org.example.b2.controller;

import lombok.RequiredArgsConstructor;
import org.example.b2.entity.Employee;
import org.example.b2.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/")
@RequiredArgsConstructor
public class HomeController {
    private final EmployeeRepository employeeRepository;
    @GetMapping("/auth/login")
    public String login(){
        return "API Public hoạt động!";
    }
    @GetMapping("/employees")
    public List<Employee> getEmployees(){
        return employeeRepository.findAll();
    }
}
