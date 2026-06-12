package com.vcube.EmployeeManagementSystem.app.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.vcube.EmployeeManagementSystem.app.dto.EmployeeDto;
import com.vcube.EmployeeManagementSystem.app.exception.ResourceNotFoundException;
import com.vcube.EmployeeManagementSystem.app.mapper.EmployeeMapper;
import com.vcube.EmployeeManagementSystem.app.model.Employee;
import com.vcube.EmployeeManagementSystem.app.repository.EmployeeRepo;
import com.vcube.EmployeeManagementSystem.app.service.EmployeeService;

import lombok.AllArgsConstructor;


@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
	
	private EmployeeRepo employeeRepo;

	public EmployeeDto createEmployee(EmployeeDto empployeeDto) {
		Employee employee=EmployeeMapper.mapToEmployee(empployeeDto);
		Employee savedEmloyee=employeeRepo.save(employee);
		return EmployeeMapper.mapToEmployeeDto(savedEmloyee);
	}

	@Override
	public EmployeeDto getEmployeeById(Long employeeid) {
		Employee employee =employeeRepo.findById(employeeid)
				.orElseThrow(() -> new ResourceNotFoundException("Employee is not exits with given id :"+employeeid));
		
		return EmployeeMapper.mapToEmployeeDto(employee);
	}

	@Override
	public List<EmployeeDto> getAllEmployees() {
		List<Employee> employees = employeeRepo.findAll();
		return employees.stream().map((employee)-> EmployeeMapper.mapToEmployeeDto(employee))
				.collect(Collectors.toList());
	}

	@Override
	public EmployeeDto updateEmployee(Long employeeid, EmployeeDto updatedEmployee) {
		Employee employee =employeeRepo.findById(employeeid).orElseThrow(()-> new ResourceNotFoundException("Employee is not exits with give id :"+ employeeid));
		employee.setFirstname(updatedEmployee.getFirstname());
		employee.setLastname(updatedEmployee.getLastname());
		employee.setEmail(updatedEmployee.getEmail());
		Employee updatedEmployeeobj=employeeRepo.save(employee);
		return EmployeeMapper.mapToEmployeeDto(updatedEmployeeobj);
	}

	@Override
	public void deleteEmployee(Long employeeid) {
		Employee employee =employeeRepo.findById(employeeid).orElseThrow(()-> new ResourceNotFoundException("Employee is not exits with give id :"+ employeeid));
		employeeRepo.deleteById(employeeid);
	}

}
