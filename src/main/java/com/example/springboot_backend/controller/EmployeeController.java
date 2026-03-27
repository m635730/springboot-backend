package com.example.springboot_backend.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springboot_backend.entity.Employee;
import com.example.springboot_backend.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin("*")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    // VIEW all employees
    // Allow Admin + Employee
    @GetMapping
    @PreAuthorize("hasAnyRole('Admin', 'Employee')")
    public List<Employee> getEmployees() {
        return service.getAll();
    }

    // VIEW single employee
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('Admin', 'Employee')")
    public Employee getEmployee(@PathVariable Long id) {
        return service.getById(id);
    }

    // CREATE employee — ONLY ADMIN
    @PostMapping
    @PreAuthorize("hasRole('Admin')")
    public Employee create(@RequestBody Employee emp) {
        return service.create(emp);
    }

    // UPDATE employee — ONLY ADMIN
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public Employee update(
            @PathVariable Long id,
            @RequestBody Employee emp) {
        return service.update(id, emp);
    }

    // DELETE employee — ONLY ADMIN
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('Admin')")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}