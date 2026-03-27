package com.example.springboot_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springboot_backend.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {}