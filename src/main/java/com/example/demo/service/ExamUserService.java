package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ExamResult;
import com.example.demo.entity.ExamUser;
import com.example.demo.repo.ExamResultRepo;
import com.example.demo.repo.ExamUserRepo;

@Service
public class ExamUserService {
	
	@Autowired
	ExamUserRepo examUserRepo;
	
	
	@Autowired
	ExamResultRepo examResultRepo;

	public void saveNewUsers(List<ExamUser> usersList) {
		
		examUserRepo.saveAll(usersList);
		
	}

	public Boolean findUser(String email, String password) {
		
		ExamUser examUser = examUserRepo.findById(email).orElse(new ExamUser());
		try {
			if(examUser.getPassword().contentEquals(password)) {
				return true;
			}
		}catch(Exception e) {
			
		}
		
		return false;
	}

	public void saveExamResult(String email, String status) {
		
		try {
			int statusCode = Integer.parseInt(status);
			if(statusCode == 3) {
				status = "PASS";
			}
			else {
				status = "FAIL";
			}
			
			
			ExamResult examResult = new ExamResult(email,status);
			
			examResultRepo.save(examResult);
		}catch(Exception e) {
			
		}
		
		
		
	}

	public List<ExamResult> getAllUsersResults() {
		
		return examResultRepo.findAll();
	}

}
