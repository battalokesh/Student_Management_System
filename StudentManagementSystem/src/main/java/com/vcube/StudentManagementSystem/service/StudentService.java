package com.vcube.StudentManagementSystem.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.vcube.StudentManagementSystem.model.Student;
import com.vcube.StudentManagementSystem.repo.StudentRepo;

@Service
public class StudentService {
	@Autowired
	StudentRepo studentrepo;
	
//	addstudent
	public Student addStudent(Student student) {
		return studentrepo.save(student);
	}
	
	
//	viewstudentbyid
	
	public Optional<Student> viewStudentById(int sid) {
		return studentrepo.findById(sid);
	}
	
	
//	viewallstudents
	public List<Student> getAllStudents(){
		return studentrepo.findAll();
	}
	
	
//	viewstudentbyname
	public Student getStudentByName(String sname) {
		return studentrepo.findBySname(sname);
	}
	
//	updatestudentbyid
	public Student updateStudent(Student student,int sid) {
		Student old=studentrepo.findById(sid).orElseThrow(() -> new RuntimeException("Student not found with this id : "+sid));
		old.setScourse(student.getScourse());
		old.setSmail(student.getSmail());
		old.setSname(student.getSname());
		return studentrepo.save(old);
		
	}
	
	
//	deletestudentbyname
	@Transactional
	public String deleteStudentBySname(String sname) {
		 studentrepo.deleteBySname(sname);
		 return "deleted .....!";
	}
	
	
	
//	deletestudentbyid
	public String deleteStudentById(int sid) {
		studentrepo.deleteById(sid);
		return "deleted successfully";
	}
	

	
	
	

}
