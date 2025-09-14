package com.student.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
	private int id;
	
	@Column(name="name")
	private String name;
	
	@Column(name="email")
	private  String email;
	
	@Column(name="phone")
	private long phone;
	
	@Column(name="gender")
	private String gender;
	 
	@OneToOne(cascade=CascadeType.ALL)
	@JoinColumn(name="address_d")
	private Address address;
	
	@OneToMany(fetch=FetchType.EAGER,mappedBy="student",cascade=CascadeType.ALL)
	private List<Certificate> certificate;
	
	@ManyToMany(fetch=FetchType.EAGER,cascade=CascadeType.ALL)
	@JoinTable(name="student_course",
	      joinColumns=@JoinColumn(name="student_id"),
	      inverseJoinColumns=@JoinColumn(name="course_id")	)
	private List<Course> course;
	
	
	
	
	
	public Student() {
		
	}


	public Student(String name, String email, long phone, String gender) {
		super();
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.gender = gender;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public long getPhone() {
		return phone;
	}


	public void setPhone(long phone) {
		this.phone = phone;
	}


	public String getGender() {
		return gender;
	}


	public void setGender(String gender) {
		this.gender = gender;
	}


	public Address getAddress() {
		return address;
	}


	public void setAddress(Address address) {
		this.address = address;
	}


	public List<Certificate> getCertificate() {
		return certificate;
	}


	public void setCertificate(List<Certificate> certificate) {
		this.certificate = certificate;
	}


	public List<Course> getCourse() {
		return course;
	}


	public void setCourse(List<Course> course) {
		this.course = course;
	}


	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", email=" + email + ", phone=" + phone + ", gender=" + gender
				+ ", address=" + address + ", certificate=" + certificate + ", course=" + course + "]";
	}


	
	
	
	
}
