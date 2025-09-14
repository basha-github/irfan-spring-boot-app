package com.example.demo.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class TestCases{
	
	@Id
	//@GeneratedValue(strategy = GenerationType.AUTO)
	//private int id;
	private String testCasesId;
	private String input;
	private String expectedOutput;
	
	@ManyToOne
	@JoinColumn(name = "questions_id")
	private Questions questionDetails;

	


	public String getTestCasesId() {
		return testCasesId;
	}

	public void setTestCasesId(String testCasesId) {
		this.testCasesId = testCasesId;
	}

	public String getInput() {
		return input;
	}

	public void setInput(String input) {
		this.input = input;
	}

	public String getExpectedOutput() {
		return expectedOutput;
	}

	public void setExpectedOutput(String expectedOutput) {
		this.expectedOutput = expectedOutput;
	}

	public Questions getQuestionDetails() {
		return questionDetails;
	}

	public void setQuestionDetails(Questions questionDetails) {
		this.questionDetails = questionDetails;
	}

	
	
	
	
	
}