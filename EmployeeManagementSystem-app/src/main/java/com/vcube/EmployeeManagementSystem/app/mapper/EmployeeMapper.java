package com.vcube.EmployeeManagementSystem.app.mapper;

import com.vcube.EmployeeManagementSystem.app.dto.EmployeeDto;
import com.vcube.EmployeeManagementSystem.app.model.Employee;

public class EmployeeMapper {

	public static EmployeeDto mapToEmployeeDto(Employee employee) {
		return new EmployeeDto(
				employee.getEmp_id(),
				employee.getFirstname(),
				employee.getLastname(),
				employee.getEmail()
				);
	}
	public static Employee mapToEmployee(EmployeeDto employeeDto) {
		return new Employee(
				employeeDto.getEmp_id(),
				employeeDto.getFirstname(),
				employeeDto.getLastname(),
				employeeDto.getEmail()
				);
	}
}
