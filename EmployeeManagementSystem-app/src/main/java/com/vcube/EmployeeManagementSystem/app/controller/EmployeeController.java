package com.vcube.EmployeeManagementSystem.app.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.EmployeeManagementSystem.app.dto.EmployeeDto;
import com.vcube.EmployeeManagementSystem.app.service.EmployeeService;

import lombok.AllArgsConstructor;

@CrossOrigin("*")
@RestController
@AllArgsConstructor
@RequestMapping("/api/v1")
public class EmployeeController {
	
	private EmployeeService employeeService;
//	Add Employee
	@PostMapping
	public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto){
		EmployeeDto savedEmployee=employeeService.createEmployee(employeeDto);
		return new ResponseEntity<>(savedEmployee,HttpStatus.CREATED);
	}
	
//	Get Employee
	@GetMapping("{id}")
	public  ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable("id") Long employeeid){
		EmployeeDto employeeDto=employeeService.getEmployeeById(employeeid);
		return ResponseEntity.ok(employeeDto);
	}
	
//	Get All Employees
	@GetMapping
	public ResponseEntity<List<EmployeeDto>> getAllEmployees(){
		List<EmployeeDto> employees = employeeService.getAllEmployees();
		return ResponseEntity.ok(employees);
	}
	
//	Update Employee
	@PutMapping("{id}")
	public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable("id") Long employeeid,@RequestBody EmployeeDto updatedEmployee){
		EmployeeDto employeeDto=employeeService.updateEmployee(employeeid, updatedEmployee);
		return ResponseEntity.ok(employeeDto);
	}
//	Delete Employee
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteEmployee(@PathVariable("id") Long employeeid){
		employeeService.deleteEmployee(employeeid);
		return ResponseEntity.ok("Employee deleted Succesfully!..");
	}

}
