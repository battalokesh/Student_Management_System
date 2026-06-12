package com.vcube.StudentManagementSystem.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.StudentManagementSystem.model.Student;
import com.vcube.StudentManagementSystem.service.StudentService;

@RestController
@RequestMapping("api/v1")
public class StudentController {
	@Autowired
	StudentService studentservice;

	
//	Insert Student
	@PostMapping("insertstudent")
	Student insertStudent(@RequestBody Student student) {
		return studentservice.addStudent(student);
	}
	
	
//	View All Students
	@GetMapping("viewallstudents")
	List<Student> getAllStudents(){
		return studentservice.getAllStudents();
	}
	
	
//	View Student By Id
	@GetMapping("getstudentbyid/{sid}")
	Optional<Student> getStudentById(@PathVariable("sid") int sid){
		return studentservice.viewStudentById(sid);
	}
	
	
//	View Student By Name
	@GetMapping("getstudentbyname/{sname}")
	Student getStudentByName(@PathVariable("sname") String sname) {
		return studentservice.getStudentByName(sname);
	}
	
	
	
//	Delete Student By Name
	@DeleteMapping("deletestudentbyname/{sname}")
	String deleteStudentByname(@PathVariable("sname") String sname) {
		return studentservice.deleteStudentBySname(sname);
	}
	
	
	
	
//	Delete Student By Id
	@DeleteMapping("deletestudentbyid/{sid}")
	String deleteStudentById(@PathVariable("sid") int sid) {
		return studentservice.deleteStudentById(sid);
	}
	
	
	
//	Upadate Student By Id
	@PostMapping("updatestudent/{sid}")
	Student updateStudentById(@RequestBody Student student,@PathVariable("sid") int sid) {
		return studentservice.updateStudent(student, sid);
	}
	

}
