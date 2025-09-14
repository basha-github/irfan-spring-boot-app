package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.TestCases;

public interface TestCasesRepo  extends JpaRepository<TestCases, Integer> {

}
