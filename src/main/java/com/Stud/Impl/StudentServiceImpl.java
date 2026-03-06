package com.Stud.Impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Stud.Entity.Students;
import com.Stud.Reprository.StudentReprository;
import com.Stud.Service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

	@Autowired
	private StudentReprository studentReprository;
	
	@Override
	public Students CreateStudent(Students student) {
 
		Students save = studentReprository.save(student);
		return save;
 	}

	@Override
	public Students UpdateStudent(Integer StudentId, Students student) {
 
		Optional<Students>  students = studentReprository.findById(StudentId);
		Students students2 = students.get();
		
		students2.setId(student.getId() );
		students2.setFirstName(student.getFirstName());
		students2.setLastName( student.getLastName());
		students2.setEmail(student.getEmail());
		
		Students save = studentReprository.save(students2);
		return save;
	}

	@Override
	public List<Students> GetAllStudents() {
 
		List<Students> students = studentReprository.findAll();
		
		return students;
	}

	@Override
	public Students GetStudentById(Integer StudentId) {
 
		Optional<Students> student = studentReprository.findById(StudentId);
		
		Students students = student.get();
		return students;
	}

	@Override
	public Void DeleteById(Integer StudentId) {
 
		studentReprository.deleteById(StudentId);
		
		return null;
	}

	
	
	
}
