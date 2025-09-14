package com.student.entities;

import java.util.Date;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name="certificate")
public class Certificate {
	
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
	private int certificateId;
    
    @Column(name="title")
	private String title;
    
    @Column(name="issuer")
	private String issuer;
    
    @Column(name="issue_date")
	private Date issuedDate;
    
    
    @ManyToOne(cascade= {CascadeType.DETACH,CascadeType.MERGE,CascadeType.PERSIST,CascadeType.REFRESH})
    @JoinColumn(name="student_id")
    private Student student;
	
	public Certificate() {
		
	}
	public Certificate(String title, String issuer, Date issuedDate) {
		super();
		this.title = title;
		this.issuer = issuer;
		this.issuedDate = issuedDate;
	}
	public int getCertificateId() {
		return certificateId;
	}
	public void setCertificateId(int certificateId) {
		this.certificateId = certificateId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getIssuer() {
		return issuer;
	}
	public void setIssuer(String issuer) {
		this.issuer = issuer;
	}
	public Date getIssuedDate() {
		return issuedDate;
	}
	public void setIssuedDate(Date issuedDate) {
		this.issuedDate = issuedDate;
	}
	
	
	public Student getStudent() {
		return student;
	}
	public void setStudent(Student student) {
		this.student = student;
	}
	@Override
	public String toString() {
		return "Certificate [certificateId=" + certificateId + ", title=" + title + ", issuer=" + issuer
				+ ", issuedDate=" + issuedDate + "]";
	}

	
	
}
