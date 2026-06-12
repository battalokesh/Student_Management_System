package com.vcube.EmployeeManagementSystem.app.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDto {
	private Long emp_id;
	private String firstname;
	private String lastname;
	private String email;

}
