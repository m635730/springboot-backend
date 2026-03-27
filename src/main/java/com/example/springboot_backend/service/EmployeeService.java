package com.example.springboot_backend.service;

import com.example.springboot_backend.entity.Employee;
import com.example.springboot_backend.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public Employee getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Employee create(Employee emp) {
        return repo.save(emp);
    }

    public Employee update(Long id, Employee emp) {
        Employee existing = repo.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setName(emp.getName());
        existing.setDepartment(emp.getDepartment());
        existing.setEmail(emp.getEmail());
        existing.setSalary(emp.getSalary());

        return repo.save(existing);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}