package com.vcube.EmployeeManagementSystem.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.vcube.EmployeeManagementSystem.app.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {

}
