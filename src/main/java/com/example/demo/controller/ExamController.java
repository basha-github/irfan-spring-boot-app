package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.ExamResult;
import com.example.demo.entity.ExamUser;
import com.example.demo.service.ExamUserService;

@RestController
@CrossOrigin("*")
public class ExamController {
	
	@Autowired
	ExamUserService examUserService;
	
	@PostMapping("/online/exam/user/add")
	public String addNewUser(@RequestBody List<ExamUser> usersList) {
		
		examUserService.saveNewUsers(usersList);
		
		return "successfully saved all users...."+usersList.size();
		
	}
	
	@GetMapping("/online/exam/user/find")
	public Boolean checkUser(@RequestParam String email,String password) {
		
		return examUserService.findUser(email,password);
	}
	
	
	@GetMapping("/exam/result/add/status")
	public String saveStatus(@RequestParam String email, String status) {
		
		
		System.out.println("email--->"+email+"...status--->"+status);
		
		examUserService.saveExamResult(email,status);
		
		
		return "user status saved in DB";
		
	}
	
	
	@GetMapping("/exam/result/get/all")
	public List<ExamResult> getAllUsersResults(){
		
		return examUserService.getAllUsersResults();
		
	}

}
