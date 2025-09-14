package com.student.dao;

import java.util.List;

import com.student.entities.Student;

public interface StudentDAO {
  
	
	public void saveStudent(Student student);
	
	public Student getStudentById(int id);
	
	public List<Student> getAllStudent();
	
	public void updateStudent(Student student);
	
	public void deleteStudent(int id);
}
