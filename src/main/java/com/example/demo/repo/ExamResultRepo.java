package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ExamResult;

public interface ExamResultRepo extends JpaRepository<ExamResult, String>{

}
