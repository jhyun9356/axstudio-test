package com.example.demo.test.entity;

import com.example.demo.common.entity.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TestEntity extends BaseEntity {
    
    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false, length = 4)
    private String name;

    private String memo;

    protected TestEntity(String name, String memo) {
        this.name = name;
        this.memo = memo;
    }

    public static TestEntity create(String name, String memo) {
        return new TestEntity(name, memo);
    }

    public void update(String name, String memo) {
        this.name = name;
        this.memo = memo;
    }
    
}
