package com.vcube.EmployeeManagementSystem.app.service;

import java.util.List;

import com.vcube.EmployeeManagementSystem.app.dto.EmployeeDto;

public interface EmployeeService {
  EmployeeDto createEmployee(EmployeeDto empployeeDto);
  EmployeeDto getEmployeeById(Long employeeid);
  List<EmployeeDto> getAllEmployees();
  EmployeeDto updateEmployee(Long employeeid,EmployeeDto updatedEmployee);
  void deleteEmployee(Long employeeid);
}
