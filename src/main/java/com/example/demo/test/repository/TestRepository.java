package com.example.demo.test.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.test.entity.TestEntity;

public interface TestRepository extends JpaRepository<TestEntity, Long> {
    
}
