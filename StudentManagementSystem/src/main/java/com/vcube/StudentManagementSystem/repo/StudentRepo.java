package com.vcube.StudentManagementSystem.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.vcube.StudentManagementSystem.model.Student;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer>{

	Student findBySname(String sname);

	@Modifying
	void deleteBySname(String sname);

}
