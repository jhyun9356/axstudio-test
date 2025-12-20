package com.example.demo.test.dto;

import com.example.demo.test.entity.TestEntity;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class TestResponse {

    private Long id;
    private String name;
    private String memo;

    public static TestResponse from(TestEntity testEntity) {
        return new TestResponse(
            testEntity.getId(),
            testEntity.getName(),
            testEntity.getMemo()
        );
    }
    
}
