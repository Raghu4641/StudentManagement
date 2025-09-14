package com.student.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table (name="address")
public class Address {

	 @Id
	 @GeneratedValue(strategy=GenerationType.AUTO)
	 private int id;
	 
	 @Column(name="street")
	 private String street;
	 
	 @Column(name="city")
	 private String city;
	 
	 @Column(name="state")
	 private String state;
	 
	 @Column(name="postalCode")
	 private String postalCode;
	 
	 @Column(name="country")
	 private String country;
	 
	 
	 @OneToOne(mappedBy="address",cascade= {CascadeType.DETACH,CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH})
	 private Student student;
	 
	 public Address() {
		 
	 }
	 public Address(String street, String city, String state, String postalCode, String country) {
		super();
		this.street = street;
		this.city = city;
		this.state = state;
		this.postalCode = postalCode;
		this.country = country;
	 }
	 public int getId() {
		 return id;
	 }
	 public void setId(int id) {
		 this.id = id;
	 }
	 public String getStreet() {
		 return street;
	 }
	 public void setStreet(String street) {
		 this.street = street;
	 }
	 public String getCity() {
		 return city;
	 }
	 public void setCity(String city) {
		 this.city = city;
	 }
	 public String getState() {
		 return state;
	 }
	 public void setState(String state) {
		 this.state = state;
	 }
	 public String getPostalCode() {
		 return postalCode;
	 }
	 public void setPostalCode(String postalCode) {
		 this.postalCode = postalCode;
	 }
	 public String getCountry() {
		 return country;
	 }
	 public void setCountry(String country) {
		 this.country = country;
	 }
	 
	 
	 
	 public Student getStudent() {
		return student;
	}
	 public void setStudent(Student student) {
		 this.student = student;
	 }
	 @Override
	 public String toString() {
		return "Address [id=" + id + ", street=" + street + ", city=" + city + ", state=" + state + ", postalCode="
				+ postalCode + ", country=" + country + "]";
	 }
	 
	 
	 
}
