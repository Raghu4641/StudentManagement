package com.studentManagement;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.student.dao.StudentDaoImp;
import com.student.entities.Address;
import com.student.entities.Certificate;
import com.student.entities.Course;
import com.student.entities.Student;

public class TestApp {

	public static void main(String[] args) {
		StudentDaoImp dao=new StudentDaoImp();
		
		// 1.Insert Student Details
		Student student=new Student("Raghu","raghu@gmail.com",9876543210L,"Male");
		Address address= new Address("1st cross Road","Bangalore","Karnataka","560001","India");
		Certificate certificate1 = new Certificate("DataBAse BAsics","Coursera",new Date());
		certificate1.setStudent(student);
		Certificate certificate2=new  Certificate("Java Certification","Udemy",new Date());
		certificate2.setStudent(student);
		ArrayList<Certificate> certificate=new ArrayList<>();
		certificate.add(certificate1);
		certificate.add(certificate2);
		Course course1 = new Course("Java Full Stack","Covers core Java, Spring Boot, React.js",6);
		Course course2 = new Course("Database Fundamentals","Covers SQL, MySQL, Hibernate ORM",2);
		ArrayList<Course> course = new ArrayList<>();
		course.add(course1);
		course.add(course2);
		student.setAddress(address);
		student.setCertificate(certificate);
		student.setCourse(course);
		dao.saveStudent(student);
		
//		
		// 2.Get student by Id
	Student student1=dao.getStudentById(1);
		System.out.println(student1);
		System.out.println(student1.getAddress());
		for(Certificate c:student1.getCertificate()) {
			System.out.println(c);
		}
		for(Course c1:student1.getCourse())
		{
			System.out.println(c1);
		}
		
//		//3.Get All Students
		List<Student> student2=dao.getAllStudent();
		for(Student s:student2) {
			System.out.println(s);
			System.out.println(s.getCertificate());
			for(Certificate c:s.getCertificate()) 
			{
				System.out.println(c);
			}
			for(Course c1 :s.getCourse())
			{
        		System.out.println(c1);
        	}
			System.out.println();
		 
		}
		
//		//4.Update Student By Id
		Student student3=dao.getStudentById(1);
		student3.setName("Mahendra");
		student3.setEmail("mahe@gmail.com");
		dao.updateStudent(student3);
		
		//5.Delete student By Id
		dao.deleteStudent(2);
	}
	

}
