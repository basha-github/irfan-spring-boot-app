package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.OnLyTestCases;
import com.example.demo.entity.QuestionResponse;
import com.example.demo.entity.Questions;
import com.example.demo.entity.TestCases;
import com.example.demo.repo.QuestionRepo;
import com.example.demo.repo.TestCasesRepo;
import com.example.demo.util.Utils;



@Service
public class QuestionService {
	
	
	@Autowired
	QuestionRepo questionRepo;
	
	@Autowired
	TestCasesRepo testCaseRepo;
	
	@Autowired
	Utils utils;

	public void saveNewQuestion(Questions questions) {
		
		
		
		List<TestCases> testCasesList = questions.getAllTestCases();
		int num = 123456;
		for (TestCases testCases : testCasesList)
		{
			//testCases.setTestCasesId(utils.generateAddressId(30));
			testCases.setTestCasesId(num+++"");
			testCases.setQuestionDetails(questions);
		}
		
		String publicQuestionId = utils.generateUserId(20);
		questions.setQuestionsId("123456");
		
		questionRepo.save(questions);
	}

	public QuestionResponse getQuestion() {
		
		Questions question = questionRepo.findById("123456").orElse(new Questions());
		
		QuestionResponse  questionResponse = new QuestionResponse();
		
		
		questionResponse.setTitle(question.getTitle());
		questionResponse.setDescription(question.getDescription());
		questionResponse.setConstraints(question.getConstraints());
		questionResponse.setExamples(question.getExamples());
		
		List<TestCases> testCasesList = testCaseRepo.findAll();
		
		List<OnLyTestCases> onlyTestCasesList = new ArrayList<OnLyTestCases>();
		
		for (TestCases testCases : testCasesList)
		{
			
			OnLyTestCases onLyTestCases = new OnLyTestCases(testCases.getInput(), testCases.getExpectedOutput());
			onlyTestCasesList.add(onLyTestCases);
		}
		questionResponse.setAllTestCases(onlyTestCasesList);
		
		return questionResponse;
	//	return questionRepo.findById(0+"").orElse(new Questions());
	}
	
	
	

}
