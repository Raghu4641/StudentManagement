package com.student.dao;

import java.util.List;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.student.entities.Student;
import com.student.util.HiberCode;

public class StudentDaoImp implements StudentDAO {

	@Override
	public void saveStudent(Student student) {
	     Transaction tx=null;

	     try(Session session=HiberCode.getSession()){
	    	tx=session.beginTransaction();
	    	session.persist(student);
	    	tx.commit();
	    	System.out.println("Successfully saved student data!");
	     }
	     catch(Exception e) {
	    	 e.printStackTrace();
	     }
	}

	@Override
	public Student getStudentById(int id) {
		Session session = HiberCode.getSession();
		Student student=session.get(Student.class,id);
		Hibernate.initialize(student.getCertificate());
		Hibernate.initialize(student.getCourse());
		session.close();
		return student;
	}

	@Override
	public List<Student> getAllStudent() {
		List<Student> students=null;
		try(Session session=HiberCode.getSession()){
			Query query=session.createQuery("From Student s",Student.class);
			students=query.getResultList();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return students;
	}

	@Override
	public void updateStudent(Student student) {
		Transaction tx=null;
		try(Session session= HiberCode.getSession()){
			tx=session.beginTransaction();
			session.merge(student);
			tx.commit();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteStudent(int id) {
             Session session=HiberCode.getSession();
             Transaction transaction=session.beginTransaction();
             Student student=session.get(Student.class, id);
             session.remove(student);
             transaction.commit();
             System.out.println("Succcessfully Id"+id+"deleted!");
            

	}

}
