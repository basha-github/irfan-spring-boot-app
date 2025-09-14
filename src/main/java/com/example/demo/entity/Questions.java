package com.example.demo.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;



@Entity
public class Questions {

	
	

	
	@Id
	private String questionsId;

	private String title;
	private String description;
	private String constraints;
	private String examples;
	@OneToMany(mappedBy = "questionDetails", cascade = CascadeType.ALL)
	private List<TestCases> allTestCases;
	
	
	
	



	



	public String getQuestionsId() {
		return questionsId;
	}



	public void setQuestionsId(String questionsId) {
		this.questionsId = questionsId;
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



	public List<TestCases> getAllTestCases() {
		return allTestCases;
	}



	public void setAllTestCases(List<TestCases> allTestCases) {
		this.allTestCases = allTestCases;
	}

	
}
