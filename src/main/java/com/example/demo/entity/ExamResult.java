package com.example.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class ExamResult {
	
	@Id
	private String email;
	private String result;
	public ExamResult() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ExamResult(String email, String result) {
		super();
		this.email = email;
		this.result = result;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	
	
	
	

}
