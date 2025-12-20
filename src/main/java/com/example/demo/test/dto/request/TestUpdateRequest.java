package com.example.demo.test.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
public class TestUpdateRequest {

    @NotBlank
    @Size(max = 4)
    private String name;

    @Size(max = 255)
    private String memo;

}
