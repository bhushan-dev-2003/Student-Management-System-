package com.Stud.Service;

import java.util.List;

import com.Stud.Entity.Students;

public interface StudentService {

	//create 
	Students CreateStudent(Students student);
	
	//update
	Students UpdateStudent(Integer StudentId,Students student);
	
	//get all
	List<Students> GetAllStudents();
	
	//get student by id
	
	Students GetStudentById(Integer StudentId);
	
	//delete by id 
	
	Void DeleteById(Integer StudentId);
	
	
	
}
