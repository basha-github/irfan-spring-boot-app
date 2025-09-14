package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.ExamUser;

public interface ExamUserRepo  extends JpaRepository<ExamUser, String> {

}
