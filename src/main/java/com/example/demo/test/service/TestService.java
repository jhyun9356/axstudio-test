package com.example.demo.test.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.test.dto.TestResponse;
import com.example.demo.test.dto.request.TestCreateRequest;
import com.example.demo.test.dto.request.TestUpdateRequest;
import com.example.demo.test.entity.TestEntity;
import com.example.demo.test.repository.TestRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TestService {

    private final TestRepository testRepository;

    public Long create(TestCreateRequest testCreateRequest) {
        TestEntity entity =
                TestEntity.create(testCreateRequest.getName(), testCreateRequest.getMemo());
        return testRepository.save(entity).getId();
    }

    @Transactional(readOnly = true)
    public TestResponse findById(Long id) {
        TestEntity entity = testRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Not found"));
        return TestResponse.from(entity);
    }

    @Transactional(readOnly = true)
    public List<TestResponse> findAll() {
        return testRepository.findAll().stream()
                .filter(e -> !e.isDeleted())
                .map(TestResponse::from)
                .toList();
    }

    public void update(Long id, TestUpdateRequest request) {
        TestEntity entity = testRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Not found"));
        entity.update(request.getName(), request.getMemo());
    }

    public void delete(Long id) {
        TestEntity entity = testRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Not found"));
        entity.delete();
    }

    public void disable(Long id) {
        testRepository.findById(id).orElseThrow().disable();
    }

    public void enable(Long id) {
        testRepository.findById(id).orElseThrow().enable();
    }

}
