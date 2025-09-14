package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.QuestionResponse;
import com.example.demo.entity.Questions;
import com.example.demo.service.QuestionService;

@RestController
@CrossOrigin("*")
public class QuestionController {
	
	
	@Autowired
	QuestionService questionService;
	
	
	
	@PostMapping("/online/compiler/questions/add")
	public String addNewQuestion(@RequestBody Questions questions) {
		
		
		questionService.saveNewQuestion(questions);
		
		
		return "successfully saved question "+questions.getTitle()+ " into the DB";
		
	}
	
	
	@GetMapping("/online/compiler/questions/get")
	public QuestionResponse getQuestion() {
		
		
		return questionService.getQuestion();
		
		
		
		
	}


}
