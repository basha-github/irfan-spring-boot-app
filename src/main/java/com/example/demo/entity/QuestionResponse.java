package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;

public class QuestionResponse {
	
	
	private String title;
	private String description;
	private String constraints;
	private String examples;
	private List<OnLyTestCases> allTestCases;
	public QuestionResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public QuestionResponse(String title, String description, String constraints, String examples,
			List<OnLyTestCases> allTestCases) {
		super();
		this.title = title;
		this.description = description;
		this.constraints = constraints;
		this.examples = examples;
		this.allTestCases = allTestCases;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getConstraints() {
		return constraints;
	}
	public void setConstraints(String constraints) {
		this.constraints = constraints;
	}
	public String getExamples() {
		return examples;
	}
	public void setExamples(String examples) {
		this.examples = examples;
	}
	public List<OnLyTestCases> getAllTestCases() {
		return allTestCases;
	}
	public void setAllTestCases(List<OnLyTestCases> allTestCases) {
		this.allTestCases = allTestCases;
	}
	
	
	
	
	

}
